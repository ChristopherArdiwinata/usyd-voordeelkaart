package hp;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import ro.a0;

/* JADX INFO: compiled from: TypeBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n extends ro.k implements ro.n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final o f35584j = o.i();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ro.k[] f35585k = new ro.k[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final ro.k f35586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final ro.k[] f35587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final o f35588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    volatile transient String f35589i;

    protected n(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, int i11, Object obj, Object obj2, boolean z11) {
        super(cls, i11, obj, obj2, z11);
        this.f35588h = oVar == null ? f35584j : oVar;
        this.f35586f = kVar;
        this.f35587g = kVarArr;
    }

    protected static StringBuilder Z(Class<?> cls, StringBuilder sb2, boolean z11) {
        if (!cls.isPrimitive()) {
            sb2.append('L');
            String name = cls.getName();
            int length = name.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = name.charAt(i11);
                if (cCharAt == '.') {
                    cCharAt = '/';
                }
                sb2.append(cCharAt);
            }
            if (z11) {
                sb2.append(';');
            }
            return sb2;
        }
        if (cls == Boolean.TYPE) {
            sb2.append('Z');
            return sb2;
        }
        if (cls == Byte.TYPE) {
            sb2.append('B');
            return sb2;
        }
        if (cls == Short.TYPE) {
            sb2.append('S');
            return sb2;
        }
        if (cls == Character.TYPE) {
            sb2.append('C');
            return sb2;
        }
        if (cls == Integer.TYPE) {
            sb2.append('I');
            return sb2;
        }
        if (cls == Long.TYPE) {
            sb2.append('J');
            return sb2;
        }
        if (cls == Float.TYPE) {
            sb2.append('F');
            return sb2;
        }
        if (cls == Double.TYPE) {
            sb2.append('D');
            return sb2;
        }
        if (cls == Void.TYPE) {
            sb2.append('V');
            return sb2;
        }
        throw new IllegalStateException("Unrecognized primitive type: " + cls.getName());
    }

    @Override // ro.n
    public void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.v2(e());
    }

    protected boolean a0(int i11) {
        return this.f66130a.getTypeParameters().length == i11;
    }

    @Override // ro.n
    public void b(com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        po.b bVar = new po.b(this, com.fasterxml.jackson.core.i.VALUE_STRING);
        hVar.g(eVar, bVar);
        a(eVar, a0Var);
        hVar.h(eVar, bVar);
    }

    protected String b0() {
        return this.f66130a.getName();
    }

    @Override // po.a
    public String e() {
        String str = this.f35589i;
        return str == null ? b0() : str;
    }

    @Override // ro.k
    public ro.k f(int i11) {
        return this.f35588h.k(i11);
    }

    @Override // ro.k
    public int g() {
        return this.f35588h.p();
    }

    @Override // ro.k
    public final ro.k i(Class<?> cls) {
        ro.k kVarI;
        ro.k[] kVarArr;
        if (cls == this.f66130a) {
            return this;
        }
        if (cls.isInterface() && (kVarArr = this.f35587g) != null) {
            int length = kVarArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                ro.k kVarI2 = this.f35587g[i11].i(cls);
                if (kVarI2 != null) {
                    return kVarI2;
                }
            }
        }
        ro.k kVar = this.f35586f;
        if (kVar == null || (kVarI = kVar.i(cls)) == null) {
            return null;
        }
        return kVarI;
    }

    @Override // ro.k
    public o j() {
        return this.f35588h;
    }

    @Override // ro.k
    public List<ro.k> o() {
        ro.k[] kVarArr = this.f35587g;
        if (kVarArr == null) {
            return Collections.EMPTY_LIST;
        }
        int length = kVarArr.length;
        return length != 0 ? length != 1 ? Arrays.asList(kVarArr) : Collections.singletonList(kVarArr[0]) : Collections.EMPTY_LIST;
    }

    @Override // ro.k
    public ro.k s() {
        return this.f35586f;
    }
}
