package ip;

import java.lang.reflect.Array;
import java.util.List;

/* JADX INFO: compiled from: ObjectBuffer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q<Object[]> f39959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q<Object[]> f39960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f39962d;

    protected final void a(Object obj, int i11, Object[] objArr, int i12) {
        int i13 = 0;
        for (q<Object[]> qVarB = this.f39959a; qVarB != null; qVarB = qVarB.b()) {
            Object[] objArrC = qVarB.c();
            int length = objArrC.length;
            System.arraycopy(objArrC, 0, obj, i13, length);
            i13 += length;
        }
        System.arraycopy(objArr, 0, obj, i13, i12);
        int i14 = i13 + i12;
        if (i14 == i11) {
            return;
        }
        throw new IllegalStateException("Should have gotten " + i11 + " entries, got " + i14);
    }

    protected void b() {
        q<Object[]> qVar = this.f39960b;
        if (qVar != null) {
            this.f39962d = qVar.c();
        }
        this.f39960b = null;
        this.f39959a = null;
        this.f39961c = 0;
    }

    public Object[] c(Object[] objArr) {
        q<Object[]> qVar = new q<>(objArr, null);
        if (this.f39959a == null) {
            this.f39960b = qVar;
            this.f39959a = qVar;
        } else {
            this.f39960b.a(qVar);
            this.f39960b = qVar;
        }
        int length = objArr.length;
        this.f39961c += length;
        if (length < 16384) {
            length += length;
        } else if (length < 262144) {
            length += length >> 2;
        }
        return new Object[length];
    }

    public int d() {
        return this.f39961c;
    }

    public void e(Object[] objArr, int i11, List<Object> list) {
        int i12;
        q<Object[]> qVarB = this.f39959a;
        while (true) {
            i12 = 0;
            if (qVarB == null) {
                break;
            }
            Object[] objArrC = qVarB.c();
            int length = objArrC.length;
            while (i12 < length) {
                list.add(objArrC[i12]);
                i12++;
            }
            qVarB = qVarB.b();
        }
        while (i12 < i11) {
            list.add(objArr[i12]);
            i12++;
        }
        b();
    }

    public Object[] f(Object[] objArr, int i11) {
        int i12 = this.f39961c + i11;
        Object[] objArr2 = new Object[i12];
        a(objArr2, i12, objArr, i11);
        b();
        return objArr2;
    }

    public <T> T[] g(Object[] objArr, int i11, Class<T> cls) {
        int i12 = this.f39961c + i11;
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i12));
        a(tArr, i12, objArr, i11);
        b();
        return tArr;
    }

    public int h() {
        Object[] objArr = this.f39962d;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    public Object[] i() {
        b();
        Object[] objArr = this.f39962d;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArr2 = new Object[12];
        this.f39962d = objArr2;
        return objArr2;
    }

    public Object[] j(Object[] objArr, int i11) {
        b();
        Object[] objArr2 = this.f39962d;
        if (objArr2 == null || objArr2.length < i11) {
            this.f39962d = new Object[Math.max(12, i11)];
        }
        System.arraycopy(objArr, 0, this.f39962d, 0, i11);
        return this.f39962d;
    }
}
