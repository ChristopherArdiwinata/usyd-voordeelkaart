package e7;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import d7.e;
import f2.l1;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import k7.g;

/* JADX INFO: compiled from: TypefaceCompatApi24Impl.java */
/* JADX INFO: loaded from: classes.dex */
class n extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f25024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Constructor<?> f25025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Method f25026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Method f25027e;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e11) {
            Log.e("TypefaceCompatApi24Impl", e11.getClass().getName(), e11);
            cls = null;
            method = null;
            method2 = null;
        }
        f25025c = constructor;
        f25024b = cls;
        f25026d = method2;
        f25027e = method;
    }

    n() {
    }

    private static boolean i(Object obj, ByteBuffer byteBuffer, int i11, int i12, boolean z11) {
        try {
            return ((Boolean) f25026d.invoke(obj, byteBuffer, Integer.valueOf(i11), null, Integer.valueOf(i12), Boolean.valueOf(z11))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface j(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(f25024b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f25027e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean k() {
        Method method = f25026d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    private static Object l() {
        try {
            return f25025c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // e7.s
    public Typeface a(Context context, e.c cVar, Resources resources, int i11) {
        Object objL = l();
        if (objL == null) {
            return null;
        }
        for (e.d dVar : cVar.a()) {
            ByteBuffer byteBufferB = t.b(context, resources, dVar.b());
            if (byteBufferB == null || !i(objL, byteBufferB, dVar.c(), dVar.e(), dVar.f())) {
                return null;
            }
        }
        return j(objL);
    }

    @Override // e7.s
    public Typeface b(Context context, CancellationSignal cancellationSignal, g.b[] bVarArr, int i11) {
        Object objL = l();
        if (objL == null) {
            return null;
        }
        l1 l1Var = new l1();
        for (g.b bVar : bVarArr) {
            Uri uriE = bVar.e();
            ByteBuffer byteBufferF = (ByteBuffer) l1Var.get(uriE);
            if (byteBufferF == null) {
                byteBufferF = t.f(context, cancellationSignal, uriE);
                l1Var.put(uriE, byteBufferF);
            }
            if (byteBufferF == null || !i(objL, byteBufferF, bVar.d(), bVar.g(), bVar.h())) {
                return null;
            }
        }
        Typeface typefaceJ = j(objL);
        if (typefaceJ == null) {
            return null;
        }
        return Typeface.create(typefaceJ, i11);
    }
}
