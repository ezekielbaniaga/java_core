#!/bin/sh

# Tested on
# openjdk version "24.0.1" 2025-04-15
# OpenJDK Runtime Environment (build 24.0.1+9-30)
# OpenJDK 64-Bit Server VM (build 24.0.1+9-30, mixed mode, sharing)

# Flag --enable-preview is for testing this feature on lower Java version
java --enable-preview Main.java
