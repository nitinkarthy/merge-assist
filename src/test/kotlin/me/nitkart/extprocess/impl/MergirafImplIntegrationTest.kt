package me.nitkart.extprocess.impl

import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import me.nitkart.extprocess.GitInputs
import me.nitkart.extprocess.Mergiraf
import java.io.File
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import kotlin.test.Test

class MergirafImplIntegrationTest {

    private val mergiraf = MergirafImpl()

    @Test
    fun `should merge files with field renaming conflicts`() {
        val tempDir = Files.createTempDirectory("mergiraf-test")
        
        try {
             val baseFileTmp = createTempFileFrom(tempDir, "Example.java.base")
             val oursFileTmp = createTempFileFrom(tempDir, "Example.java.ours")
             val theirsFileTmp = createTempFileFrom(tempDir, "Example.java.theirs")
             val originalFileTmp = createTempFileFrom(tempDir, "Example.java.inrepo")

            val initialOursFile = oursFileTmp.readText()
            val initialOriginalFile = originalFileTmp.readText()

            printFiles(
                "base" to baseFileTmp,
                "ours" to oursFileTmp,
                "theirs" to theirsFileTmp,
                "original" to originalFileTmp,
            )

            val gitInputs = GitInputs(
                baseFilePath = baseFileTmp.absolutePath,
                oursFilePath = oursFileTmp.absolutePath,
                theirsFilePath = theirsFileTmp.absolutePath,
                conflictMarkerSize = 7,
                baseConflictLabel = "Commit XB",
                oursConflictLabel = "Commit XO",
                theirsConflictLabel = "Commit XT",
                pathOfFileBeingMerged = originalFileTmp.absolutePath,
            )
            
            val mergirafResult = mergiraf.merge(gitInputs)

            printFiles(
                "base" to baseFileTmp,
                "ours" to oursFileTmp,
                "theirs" to theirsFileTmp,
                "original" to originalFileTmp,
            )

            mergirafResult shouldBe Mergiraf.Result.MERGE_SUCCESS
        } finally {
            tempDir.toFile().deleteRecursively()
        }
    }

    private fun printFiles(
        pair: Pair<String, File>,
        pair2: Pair<String, File>,
        pair3: Pair<String, File>,
        pair4: Pair<String, File>
    ) {
        println("${pair.first}:\n ${pair.second.readText()}")
        println("${pair2.first}:\n ${pair2.second.readText()}")
        println("${pair3.first}:\n ${pair3.second.readText()}")
        println("${pair4.first}:\n ${pair4.second.readText()}")
    }

    private fun createTempFileFrom(tempDir: Path, fileName: String): File {
        val baseFileTmp = tempDir.resolve(fileName).toFile()
        val baseResource = this::class.java.getResourceAsStream("/merge-samples/${fileName}")
        baseResource shouldNotBe null
        Files.copy(baseResource!!, baseFileTmp.toPath(), StandardCopyOption.REPLACE_EXISTING)
        return baseFileTmp
    }
}