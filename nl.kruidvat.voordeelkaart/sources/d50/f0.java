package d50;

import java.util.EnumMap;

/* JADX INFO: compiled from: JavaTypeQualifiersByElementType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap<c, w> f23109a;

    public f0(EnumMap<c, w> defaultQualifiers) {
        kotlin.jvm.internal.s.i(defaultQualifiers, "defaultQualifiers");
        this.f23109a = defaultQualifiers;
    }

    public final w a(c cVar) {
        return this.f23109a.get(cVar);
    }

    public final EnumMap<c, w> b() {
        return this.f23109a;
    }
}
