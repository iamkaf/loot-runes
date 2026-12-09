plugins {
    id("dev.kikugie.stonecutter")
    id("com.iamkaf.amber.loom-remap") apply false
    id("com.iamkaf.amber.loom") apply false
    id("com.iamkaf.multiloader.root")
    id("com.iamkaf.teakit") version "0.19.0"
}

stonecutter active "26.4".let { multiloaderStonecutter.active(it) }

multiloaderArtifacts {
    horizontalMerge {
        enabled.set(true)
        versions.addAll("1.21.11", "26.1", "26.1.1", "26.1.2", "26.2", "26.4")
        acknowledgeUnsafeVersion("1.21.11")
    }
}
