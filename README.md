# Tiltfile Support (JetBrains / PhpStorm)

Support for Tiltfile in JetBrains IDEs (targeting PhpStorm).

## Features
- Syntax highlighting for Tiltfile (Starlark-like)
- Basic completion for keywords and Tilt builtins
- File type support for `Tiltfile` and `*.tilt`
- Line comments with `#`

## Compatibility
- Since build: 233
- Until build: 261.*

## Build the plugin

Prerequisites:
- JDK 17 (local install) or allow Gradle toolchain download
- Gradle 8+

Build:
```sh
gradle buildPlugin
```

Output:
- `build/distributions/*.zip`

Run in a sandboxed IDE:
```sh
gradle runIde
```

## Customize completions
Builtins are stored in `src/main/resources/tilt/builtins.txt`.

## License
MIT. See `LICENSE`.
