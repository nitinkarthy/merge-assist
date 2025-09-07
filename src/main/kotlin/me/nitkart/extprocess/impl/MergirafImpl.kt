package me.nitkart.extprocess.impl

import me.nitkart.extprocess.GitInputs
import me.nitkart.extprocess.Mergiraf
import java.util.concurrent.TimeUnit

class MergirafImpl : Mergiraf {
    
    override fun merge(inputs: GitInputs): Mergiraf.Result {
        if (!isInstalled()) {
            val installResult = install()
            if (!installResult) {
                throw RuntimeException("Failed to install mergiraf")
            }
        }

        val processBuilder = ProcessBuilder(inputs.toCommandArgs())
        println("Executing command: ${processBuilder.command()}")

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
        } catch (e: Exception) {
            false
        }
    }
    
    private fun install(): Boolean {
        return try {
            val installCommand = "curl -L https://github.com/Symbolk/mergiraf/releases/latest/download/mergiraf-linux -o /usr/local/bin/mergiraf && chmod +x /usr/local/bin/mergiraf"
            
            val processBuilder = ProcessBuilder("bash", "-c", installCommand)
            processBuilder.redirectErrorStream(true)
            
            val process = processBuilder.start()
            val exitCode = process.waitFor(60, TimeUnit.SECONDS)
            
            exitCode && process.exitValue() == 0
        } catch (e: Exception) {
            false
        }
    }
}