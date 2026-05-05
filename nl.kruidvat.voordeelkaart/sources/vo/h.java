package vo;

import java.io.IOException;

/* JADX INFO: compiled from: FailingDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class h extends wo.c0<Object> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final String f81438e;

    public h(String str) {
        this(Object.class, str);
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        gVar2.I0(this, this.f81438e, new Object[0]);
        return null;
    }

    public h(Class<?> cls, String str) {
        super(cls);
        this.f81438e = str;
    }
}
