package p019h1;

/* JADX INFO: loaded from: classes.dex */
public final class U {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        ((U) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return -2107977516;
    }

    public final String toString() {
        return "SettingItem(key=enabled, title=启用模块, desc=总开关，改动后需重启作用域进程)";
    }
}
