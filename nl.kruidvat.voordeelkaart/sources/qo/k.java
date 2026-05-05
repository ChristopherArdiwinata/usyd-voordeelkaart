package qo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: JsonParserSequence.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final com.fasterxml.jackson.core.g[] f63538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final boolean f63539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f63540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f63541g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected k(boolean z11, com.fasterxml.jackson.core.g[] gVarArr) {
        super(gVarArr[0]);
        boolean z12 = false;
        this.f63539e = z11;
        if (z11 && this.f63537c.d2()) {
            z12 = true;
        }
        this.f63541g = z12;
        this.f63538d = gVarArr;
        this.f63540f = 1;
    }

    public static k z2(boolean z11, com.fasterxml.jackson.core.g gVar, com.fasterxml.jackson.core.g gVar2) {
        boolean z12 = gVar instanceof k;
        if (!z12 && !(gVar2 instanceof k)) {
            return new k(z11, new com.fasterxml.jackson.core.g[]{gVar, gVar2});
        }
        ArrayList arrayList = new ArrayList();
        if (z12) {
            ((k) gVar).y2(arrayList);
        } else {
            arrayList.add(gVar);
        }
        if (gVar2 instanceof k) {
            ((k) gVar2).y2(arrayList);
        } else {
            arrayList.add(gVar2);
        }
        return new k(z11, (com.fasterxml.jackson.core.g[]) arrayList.toArray(new com.fasterxml.jackson.core.g[arrayList.size()]));
    }

    protected com.fasterxml.jackson.core.i A2() throws IOException {
        com.fasterxml.jackson.core.i iVarP2;
        do {
            int i11 = this.f63540f;
            com.fasterxml.jackson.core.g[] gVarArr = this.f63538d;
            if (i11 >= gVarArr.length) {
                return null;
            }
            this.f63540f = i11 + 1;
            com.fasterxml.jackson.core.g gVar = gVarArr[i11];
            this.f63537c = gVar;
            if (this.f63539e && gVar.d2()) {
                return this.f63537c.n0();
            }
            iVarP2 = this.f63537c.p2();
        } while (iVarP2 == null);
        return iVarP2;
    }

    protected boolean B2() {
        int i11 = this.f63540f;
        com.fasterxml.jackson.core.g[] gVarArr = this.f63538d;
        if (i11 >= gVarArr.length) {
            return false;
        }
        this.f63540f = i11 + 1;
        this.f63537c = gVarArr[i11];
        return true;
    }

    @Override // com.fasterxml.jackson.core.g, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        do {
            this.f63537c.close();
        } while (B2());
    }

    @Override // com.fasterxml.jackson.core.g
    public com.fasterxml.jackson.core.i p2() throws IOException {
        com.fasterxml.jackson.core.g gVar = this.f63537c;
        if (gVar == null) {
            return null;
        }
        if (this.f63541g) {
            this.f63541g = false;
            return gVar.z();
        }
        com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
        return iVarP2 == null ? A2() : iVarP2;
    }

    @Override // com.fasterxml.jackson.core.g
    public com.fasterxml.jackson.core.g w2() throws IOException {
        if (this.f63537c.z() == com.fasterxml.jackson.core.i.START_OBJECT || this.f63537c.z() == com.fasterxml.jackson.core.i.START_ARRAY) {
            int i11 = 1;
            while (true) {
                com.fasterxml.jackson.core.i iVarP2 = p2();
                if (iVarP2 == null) {
                    break;
                }
                if (!iVarP2.j()) {
                    if (iVarP2.i() && i11 - 1 == 0) {
                        break;
                    }
                } else {
                    i11++;
                }
            }
        }
        return this;
    }

    protected void y2(List<com.fasterxml.jackson.core.g> list) {
        int length = this.f63538d.length;
        for (int i11 = this.f63540f - 1; i11 < length; i11++) {
            com.fasterxml.jackson.core.g gVar = this.f63538d[i11];
            if (gVar instanceof k) {
                ((k) gVar).y2(list);
            } else {
                list.add(gVar);
            }
        }
    }
}
