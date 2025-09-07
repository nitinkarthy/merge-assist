package me.nitkart.extprocess.impl

import me.nitkart.extprocess.GitInputs
import me.nitkart.extprocess.Mergiraf
import java.util.concurrent.TimeUnit

class MergirafImpl : Mergiraf {

    override fun merge(inputs: GitInputs): Mergiraf.Result {
        if (!isInstalled()) {
            throw RuntimeException("mergiraf not installed. Please install it before running this program")
        }

        val processBuilder = ProcessBuilder(inputs.toCommandArgs())

        processBuilder.redirectOutput(ProcessBuilder.Redirect.INHERIT)
        processBuilder.redirectErrorStream(true)

        return try {
            val process = processBuilder.start()
            val exitCode = process.waitFor(30, TimeUnit.SECONDS)

            if (!exitCode) {
                throw RuntimeException("Mergiraf process timed out")
            }

            when (process.exitValue()) {
                0 -> Mergiraf.Result.MERGE_SUCCESS
                1 -> Mergiraf.Result.CONFLICTS_REMAIN
                else -> throw RuntimeException("Mergiraf failed with exit code: ${process.exitValue()}")
            }
        } catch (e: Exception) {
            throw RuntimeException("Failed to execute mergiraf: ${e.message}", e)
        }
    }

    private fun isInstalled(): Boolean {
        return try {
            val processBuilder = ProcessBuilder("which", "mergiraf")
            val process = processBuilder.start()
            val exitCode = process.waitFor(5, TimeUnit.SECONDS)
            exitCode && process.exitValue() == 0
        } catch (_: Exception) {
            false
        }
    }
}