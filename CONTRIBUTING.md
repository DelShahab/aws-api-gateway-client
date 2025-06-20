# Contributing to AWS API Gateway Java Client

Thank you for considering contributing to this project! This document provides guidelines and instructions for contributing.

## Code of Conduct

By participating in this project, you agree to maintain a respectful and inclusive environment for everyone.

## How to Contribute

### Reporting Bugs

If you find a bug, please create an issue with the following information:
- Clear description of the bug
- Steps to reproduce
- Expected behavior
- Screenshots if applicable
- Environment details (OS, Java version, etc.)

### Suggesting Features

We welcome feature suggestions! Please create an issue with:
- Clear description of the feature
- Any relevant examples or use cases
- Why this feature would be beneficial

### Pull Requests

1. Fork the repository
2. Create your feature branch: `git checkout -b feature/amazing-feature`
3. Commit your changes: `git commit -m 'Add some amazing feature'`
4. Push to the branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

### Development Setup

1. Fork and clone the repository
2. Install Java 17 and Maven
3. Run `mvn clean install` to build the project
4. Run `mvn test` to run tests

## Style Guide

- Follow standard Java conventions
- Use meaningful variable and method names
- Add JavaDoc comments for all public methods and classes
- Write unit tests for new features

## Commit Message Guidelines

Format: `[type]: Short description`

Types:
- `feat`: New features
- `fix`: Bug fixes
- `docs`: Documentation changes
- `style`: Code style changes (formatting, etc.)
- `refactor`: Code refactoring
- `test`: Adding or modifying tests
- `chore`: Maintenance tasks

Example: `feat: Add pagination to deployments endpoint`

## License

By contributing, you agree that your contributions will be licensed under the project's MIT License.
