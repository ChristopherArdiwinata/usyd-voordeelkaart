package androidx.constraintlayout.core.parser;

import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: compiled from: CLObject.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends androidx.constraintlayout.core.parser.a implements Iterable<c> {

    /* JADX INFO: compiled from: CLObject.java */
    private static class a implements Iterator<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        d f5316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5317b = 0;

        a(d dVar) {
            this.f5316a = dVar;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c next() {
            c cVar = (c) this.f5316a.f5309f.get(this.f5317b);
            this.f5317b++;
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5317b < this.f5316a.size();
        }
    }

    public d(char[] cArr) {
        super(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.a
    @NonNull
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public d a() {
        return (d) super.a();
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return new a(this);
    }
}
