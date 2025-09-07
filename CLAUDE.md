# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Kotlin-based project called "merge-assist that is intended to assist developers in resolving merge conflicts.
It is intended to be used in conjunction with Git CLI and Mergiraf tool which is a git merge driver that detects and 
resolves merge conflicts based on language understanding of the files which has conflicts. But mergiraf does not have 
support for some project customized merge strategies like merging renamed fields etc. Rather that extending mergiraf which
is a Rust based project, this project aims to supplement the missing features. The intended use of this tool is to wrap
mergiraf and provide this tool as a git merge driver. On getting the inputs from git based on diff3, this tool will first
invoke mergiraf and then if the output still has pending conflicts, will work to attempt to resolve them. It is expected
that this tool will have modular merger resolution strategies which can be turned on/off. One of the conflict resolution
strategies would be to use an LLM to attempt to resolve the conflict finally.
The project uses JavaParser for analyzing Java source code and extracting metadata like field declarations, line numbers, 
and AST structures and using that information to attempt to resolve merge conflicts.

## Build System & Commands

This project uses Gradle with the Kotlin JVM plugin.

### Common Commands
- `./gradlew build` - Build the project and run tests
- `./gradlew test` - Run all tests
- `./gradlew clean` - Clean build artifacts
- `./gradlew check` - Run all verification tasks
- `./gradlew jar` - Create JAR file

### Project Structure
- `src/test/kotlin/` - Test files (currently contains experimental code in `ExperimentScratchpad.kt`)
- Main source directory appears to be empty, suggesting this is an early-stage project

## Dependencies

Key dependencies include:
- JavaParser Symbol Solver Core (3.27.0) - For parsing and analyzing Java code
- Koog Agents (0.4.1) - AI/agent framework 
- Kotest (6.0.2) - Testing framework for assertions
- JUnit Platform - Test execution

## Technical Details

- Kotlin JVM toolchain: Java 17
- Project group: `me.nitkart`
- Current focus appears to be on Java source code analysis using JavaParser
- The experimental code demonstrates parsing Java source, extracting field declarations, and getting line number ranges

## Development Notes

The project currently exists primarily as experimentation with JavaParser capabilities, including YAML AST output and field declaration analysis with precise source location tracking.