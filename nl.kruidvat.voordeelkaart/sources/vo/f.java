package vo;

import java.io.IOException;

/* JADX INFO: compiled from: ErrorThrowingDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends ro.l<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Error f81425a;

    public f(NoClassDefFoundError noClassDefFoundError) {
        this.f81425a = noClassDefFoundError;
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        throw this.f81425a;
    }
}
