package ar;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f9022a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f9023b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    g f9024c;

    public final h a(Object obj, Object obj2) {
        int i11 = this.f9023b + 1;
        Object[] objArr = this.f9022a;
        int length = objArr.length;
        int i12 = i11 + i11;
        if (i12 > length) {
            this.f9022a = Arrays.copyOf(objArr, b.a(length, i12));
        }
        a1.a(obj, obj2);
        Object[] objArr2 = this.f9022a;
        int i13 = this.f9023b;
        int i14 = i13 + i13;
        objArr2[i14] = obj;
        objArr2[i14 + 1] = obj2;
        this.f9023b = i13 + 1;
        return this;
    }

    public final i b() {
        g gVar = this.f9024c;
        if (gVar != null) {
            throw gVar.a();
        }
        q qVarH = q.h(this.f9023b, this.f9022a, this);
        g gVar2 = this.f9024c;
        if (gVar2 == null) {
            return qVarH;
        }
        throw gVar2.a();
    }
}
