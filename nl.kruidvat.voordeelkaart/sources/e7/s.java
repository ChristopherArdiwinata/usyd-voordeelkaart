package e7;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import com.adjust.sdk.Constants;
import d7.e;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import k7.g;

/* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<Long, e.c> f25035a = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
    class a implements b<g.b> {
        a() {
        }

        @Override // e7.s.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int b(g.b bVar) {
            return bVar.g();
        }

        @Override // e7.s.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(g.b bVar) {
            return bVar.h();
        }
    }

    /* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
    private interface b<T> {
        boolean a(T t11);

        int b(T t11);
    }

    s() {
    }

    private static <T> T f(T[] tArr, int i11, b<T> bVar) {
        return (T) g(tArr, (i11 & 1) == 0 ? Constants.MINIMAL_ERROR_STATUS_CODE : 700, (i11 & 2) != 0, bVar);
    }

    private static <T> T g(T[] tArr, int i11, boolean z11, b<T> bVar) {
        T t11 = null;
        int i12 = Integer.MAX_VALUE;
        for (T t12 : tArr) {
            int iAbs = (Math.abs(bVar.b(t12) - i11) * 2) + (bVar.a(t12) == z11 ? 0 : 1);
            if (t11 == null || i12 > iAbs) {
                t11 = t12;
                i12 = iAbs;
            }
        }
        return t11;
    }

    public Typeface a(Context context, e.c cVar, Resources resources, int i11) {
        throw null;
    }

    public Typeface b(Context context, CancellationSignal cancellationSignal, g.b[] bVarArr, int i11) {
        throw null;
    }

    public Typeface c(Context context, CancellationSignal cancellationSignal, List<g.b[]> list, int i11) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    protected Typeface d(Context context, InputStream inputStream) {
        File fileE = t.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (t.d(fileE, inputStream)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    public Typeface e(Context context, Resources resources, int i11, String str, int i12) {
        File fileE = t.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (t.c(fileE, resources, i11)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    protected g.b h(g.b[] bVarArr, int i11) {
        return (g.b) f(bVarArr, i11, new a());
    }
}
