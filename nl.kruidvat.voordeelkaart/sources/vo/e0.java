package vo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import ro.d;

/* JADX INFO: compiled from: ValueInjector.java */
/* JADX INFO: loaded from: classes4.dex */
public class e0 extends d.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final Object f81424f;

    public e0(ro.w wVar, ro.k kVar, yo.k kVar2, Object obj) {
        super(wVar, kVar, null, kVar2, ro.v.f66172i);
        this.f81424f = obj;
    }

    public Object e(ro.g gVar, Object obj) throws JsonMappingException {
        return gVar.J(this.f81424f, this, obj);
    }

    public void f(ro.g gVar, Object obj) throws IOException {
        this.f66111e.o(obj, e(gVar, obj));
    }
}
