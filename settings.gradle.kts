plugins {
    // CI runner 只装 JDK 21，而项目 toolchain 是 25：靠 foojay 在线自动供给匹配的 JDK
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "ConstructionWand"
