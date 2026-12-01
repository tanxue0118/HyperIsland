package p027k0;

/* JADX INFO: loaded from: classes.dex */
public interface I0 {
    long a();

    float b();

    default long c() {
        float f = 48;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
    }

    default float d() {
        return Float.MAX_VALUE;
    }

    long e();
}
