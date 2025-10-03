# Copilot Instructions for AI Coding Agents

## Project Overview
This codebase contains a collection of Java programs focused on Data Structures and Algorithms (DSA). Each file typically implements a single algorithm or concept, such as searching, sorting, recursion, number theory, and array manipulation. There is no central application entry point; instead, each `.java` file is self-contained and can be compiled and run independently.

## File Organization
- Each algorithm or concept is implemented in its own pair of files: `<name>.java` (source) and `<name>.class` (compiled output).
- Example files: `Array.java`, `Sorting.java`, `primeNum.java`, `recursion.java`, etc.
- No package structure or subdirectories; all files are in the root folder.

## Developer Workflows
- **Compile**: Use `javac <filename>.java` to compile individual files. Example: `javac Array.java`
- **Run**: Use `java <classname>` to execute. Example: `java Array`
- There are no build scripts or automation tools; manual compilation and execution are standard.
- No test framework or test files are present.

## Coding Patterns & Conventions
- Each `.java` file usually contains a single public class with a `main` method for demonstration.
- Naming convention: Class names match filenames (e.g., `Array.java` contains `class Array`).
- No external dependencies; all code uses standard Java libraries.
- No advanced OOP patterns, frameworks, or modularization.
- Minimal use of comments and documentation within source files.

## Integration Points
- No external services, APIs, or libraries are integrated.
- No cross-file communication; each file is standalone.

## Examples
- To add a new algorithm, create a new `<algorithm>.java` file with a matching class name and a `main` method.
- To update an existing algorithm, edit the corresponding `.java` file and recompile.

## Key Files
- All `.java` files in the root directory are primary sources.
- No README or documentation files exist; this file serves as the main guide for AI agents.

## Recommendations for AI Agents
- When generating new code, follow the single-class-per-file pattern and match filenames to class names.
- Avoid introducing external dependencies or complex build tools.
- Keep code self-contained and runnable via standard Java commands.
- If adding documentation, use concise comments within the source files.

---

If any section is unclear or missing important details, please provide feedback to improve these instructions.