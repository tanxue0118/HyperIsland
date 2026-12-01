package p002a1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2037d;

    public l(int i2, int i3, long j2, long j3) {
        this.f2034a = i2;
        this.f2035b = i3;
        this.f2036c = j2;
        this.f2037d = j3;
    }

    public static l a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            l lVar = new l(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return lVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f2034a);
            dataOutputStream.writeInt(this.f2035b);
            dataOutputStream.writeLong(this.f2036c);
            dataOutputStream.writeLong(this.f2037d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f2035b == lVar.f2035b && this.f2036c == lVar.f2036c && this.f2034a == lVar.f2034a && this.f2037d == lVar.f2037d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f2035b), Long.valueOf(this.f2036c), Integer.valueOf(this.f2034a), Long.valueOf(this.f2037d));
    }
}
