package me.nitkart.extprocess

interface Mergiraf {
    fun merge(inputs: GitInputs): Result
    
    enum class Result(val value: Int) {
        MERGE_SUCCESS(0), 
        CONFLICTS_REMAIN(1) 
    }
}

/**
 * Represents the inputs required for a Git merge operation.
 *
 * @property baseFilePath The path to a temporary file that holds the contents of the base version, represented by `%O` ( /tmp/config.json.base).
 * @property oursFilePath The path to a temporary file that holds the contents of ours version, represented by `%A` ( /tmp/config.json.ours).
 * @property theirsFilePath The path to a temporary file that holds the contents of theirs version, represented by `%B` ( /tmp/config.json.theirs).
 * @property conflictMarkerSize The size of the conflict markers used during the merge operation, represented by `%L` ( 7).
 * @property baseConflictLabel The conflict label to be used for the base, represented by `%S` ( commit A).
 * @property oursConflictLabel The conflict label to be used for ours, represented by `%X` ( commit X).
 * @property theirsConflictLabel The conflict label to be used for theirs, represented by `%Y` ( commit Y).
 * @property pathOfFileBeingMerged The pathname in which the merged result will be stored, relative to the repository root, represented by `%P` ( config.json).
 */
data class GitInputs(
    val baseFilePath: String,
    val oursFilePath: String,
    val theirsFilePath: String,
    val conflictMarkerSize: Int,
    val oursConflictLabel: String,
    val theirsConflictLabel: String,
    val pathOfFileBeingMerged: String,
    val baseConflictLabel: String
) {
    fun toCommandArgs(): List<String> = listOf(
        "mergiraf", "merge", "--git",
        baseFilePath,
        oursFilePath,
        theirsFilePath,
        "-l", "7",
        "-s", baseConflictLabel,
        "-x", oursConflictLabel,
        "-y", theirsConflictLabel,
        "-p", pathOfFileBeingMerged,
        "--language", "java"
    )

    fun toCommandString(): String = toCommandArgs().joinToString(" ")
}
