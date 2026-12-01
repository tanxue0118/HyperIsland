# 超级岛 Pro 混淆规则
# 业务类全部保留（反射、manifest、xposed 回调都按名找）
-keep class com.auto.superisland.** { *; }

# ── libxposed 模块入口必须按名保留，否则框架找不到入口类 ──
-dontwarn io.github.libxposed.annotation.**
-adaptresourcefilecontents META-INF/xposed/java_init.list
-keep,allowoptimization,allowobfuscation public class * extends io.github.libxposed.api.XposedModule {
    public <init>();
}

# ── systemui 侧 hook 类：靠反射调，不能被裁 ──
-keep class com.auto.superisland.xposed.** { *; }

# miuix / Compose
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**
-dontwarn org.jetbrains.annotations.**
-dontwarn kotlinx.**
