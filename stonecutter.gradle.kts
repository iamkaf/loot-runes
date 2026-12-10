plugins {
    id("dev.kikugie.stonecutter")
    id("com.iamkaf.amber.loom-remap") apply false
    id("com.iamkaf.amber.loom") apply false
    id("com.iamkaf.multiloader.root")
    id("com.iamkaf.teakit")
}

stonecutter active "26.4".let { multiloaderStonecutter.active(it) }

multiloaderArtifacts {
    horizontalMerge {
        enabled.set(true)
        acknowledgeUnsafeVersion("1.21.11")
    }
}
