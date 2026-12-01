package t1;

import D1.k;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4942e;
    public final /* synthetic */ k f;

    public a(k kVar) {
        this.f = kVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.f4941d == null && !this.f4942e) {
            String line = ((BufferedReader) this.f.f696b).readLine();
            this.f4941d = line;
            if (line == null) {
                this.f4942e = true;
            }
        }
        return this.f4941d != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f4941d;
        this.f4941d = null;
        i.b(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
