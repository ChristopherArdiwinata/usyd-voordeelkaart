package no;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.h;

/* JADX INFO: compiled from: JsonWriteContext.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final e f54969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected a f54970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f54971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f54972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected Object f54973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f54974i;

    protected e(int i11, e eVar, a aVar) {
        this.f14826a = i11;
        this.f54969d = eVar;
        this.f54970e = aVar;
        this.f14827b = -1;
    }

    private final void l(a aVar, String str) throws JsonProcessingException {
        if (aVar.c(str)) {
            Object objB = aVar.b();
            throw new JsonGenerationException("Duplicate field '" + str + "'", objB instanceof com.fasterxml.jackson.core.e ? (com.fasterxml.jackson.core.e) objB : null);
        }
    }

    public static e r(a aVar) {
        return new e(0, null, aVar);
    }

    @Override // com.fasterxml.jackson.core.h
    public final String b() {
        return this.f54972g;
    }

    @Override // com.fasterxml.jackson.core.h
    public Object c() {
        return this.f54973h;
    }

    @Override // com.fasterxml.jackson.core.h
    public void j(Object obj) {
        this.f54973h = obj;
    }

    public e m() {
        this.f54973h = null;
        return this.f54969d;
    }

    public e n() {
        e eVar = this.f54971f;
        if (eVar != null) {
            return eVar.u(1);
        }
        a aVar = this.f54970e;
        e eVar2 = new e(1, this, aVar == null ? null : aVar.a());
        this.f54971f = eVar2;
        return eVar2;
    }

    public e o(Object obj) {
        e eVar = this.f54971f;
        if (eVar != null) {
            return eVar.v(1, obj);
        }
        a aVar = this.f54970e;
        e eVar2 = new e(1, this, aVar == null ? null : aVar.a(), obj);
        this.f54971f = eVar2;
        return eVar2;
    }

    public e p() {
        e eVar = this.f54971f;
        if (eVar != null) {
            return eVar.u(2);
        }
        a aVar = this.f54970e;
        e eVar2 = new e(2, this, aVar == null ? null : aVar.a());
        this.f54971f = eVar2;
        return eVar2;
    }

    public e q(Object obj) {
        e eVar = this.f54971f;
        if (eVar != null) {
            return eVar.v(2, obj);
        }
        a aVar = this.f54970e;
        e eVar2 = new e(2, this, aVar == null ? null : aVar.a(), obj);
        this.f54971f = eVar2;
        return eVar2;
    }

    public a s() {
        return this.f54970e;
    }

    @Override // com.fasterxml.jackson.core.h
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final e f() {
        return this.f54969d;
    }

    public e u(int i11) {
        this.f14826a = i11;
        this.f14827b = -1;
        this.f54972g = null;
        this.f54974i = false;
        this.f54973h = null;
        a aVar = this.f54970e;
        if (aVar != null) {
            aVar.d();
        }
        return this;
    }

    public e v(int i11, Object obj) {
        this.f14826a = i11;
        this.f14827b = -1;
        this.f54972g = null;
        this.f54974i = false;
        this.f54973h = obj;
        a aVar = this.f54970e;
        if (aVar != null) {
            aVar.d();
        }
        return this;
    }

    public e w(a aVar) {
        this.f54970e = aVar;
        return this;
    }

    public int x(String str) throws JsonProcessingException {
        if (this.f14826a != 2 || this.f54974i) {
            return 4;
        }
        this.f54974i = true;
        this.f54972g = str;
        a aVar = this.f54970e;
        if (aVar != null) {
            l(aVar, str);
        }
        return this.f14827b < 0 ? 0 : 1;
    }

    public int y() {
        int i11 = this.f14826a;
        if (i11 == 2) {
            if (!this.f54974i) {
                return 5;
            }
            this.f54974i = false;
            this.f14827b++;
            return 2;
        }
        if (i11 == 1) {
            int i12 = this.f14827b;
            this.f14827b = i12 + 1;
            return i12 < 0 ? 0 : 1;
        }
        int i13 = this.f14827b + 1;
        this.f14827b = i13;
        return i13 == 0 ? 0 : 3;
    }

    protected e(int i11, e eVar, a aVar, Object obj) {
        this.f14826a = i11;
        this.f54969d = eVar;
        this.f54970e = aVar;
        this.f14827b = -1;
        this.f54973h = obj;
    }
}
