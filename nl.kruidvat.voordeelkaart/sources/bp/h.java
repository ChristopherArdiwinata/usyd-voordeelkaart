package bp;

import com.fasterxml.jackson.core.i;
import io.e0;
import java.io.IOException;
import po.b;
import qo.r;

/* JADX INFO: compiled from: TypeSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: compiled from: TypeSerializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10633a;

        static {
            int[] iArr = new int[e0.a.values().length];
            f10633a = iArr;
            try {
                iArr[e0.a.EXISTING_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10633a[e0.a.EXTERNAL_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10633a[e0.a.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10633a[e0.a.WRAPPER_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10633a[e0.a.WRAPPER_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public abstract h a(ro.d dVar);

    public abstract String b();

    public abstract e0.a c();

    public po.b d(Object obj, i iVar) {
        po.b bVar = new po.b(obj, iVar);
        int i11 = a.f10633a[c().ordinal()];
        if (i11 == 1) {
            bVar.f61775e = b.a.PAYLOAD_PROPERTY;
            bVar.f61774d = b();
            return bVar;
        }
        if (i11 == 2) {
            bVar.f61775e = b.a.PARENT_PROPERTY;
            bVar.f61774d = b();
            return bVar;
        }
        if (i11 == 3) {
            bVar.f61775e = b.a.METADATA_PROPERTY;
            bVar.f61774d = b();
            return bVar;
        }
        if (i11 == 4) {
            bVar.f61775e = b.a.WRAPPER_ARRAY;
            return bVar;
        }
        if (i11 != 5) {
            r.a();
            return bVar;
        }
        bVar.f61775e = b.a.WRAPPER_OBJECT;
        return bVar;
    }

    public po.b e(Object obj, i iVar, Object obj2) {
        po.b bVarD = d(obj, iVar);
        bVarD.f61773c = obj2;
        return bVarD;
    }

    public po.b f(Object obj, Class<?> cls, i iVar) {
        po.b bVarD = d(obj, iVar);
        bVarD.f61772b = cls;
        return bVarD;
    }

    public abstract po.b g(com.fasterxml.jackson.core.e eVar, po.b bVar) throws IOException;

    public abstract po.b h(com.fasterxml.jackson.core.e eVar, po.b bVar) throws IOException;
}
