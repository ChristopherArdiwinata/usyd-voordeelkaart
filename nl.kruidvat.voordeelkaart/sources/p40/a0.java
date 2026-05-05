package p40;

import o60.j;

/* JADX INFO: compiled from: InlineClassRepresentation.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a0<Type extends o60.j> extends q1<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t50.f f60899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f60900b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(t50.f underlyingPropertyName, Type underlyingType) {
        super(null);
        kotlin.jvm.internal.s.i(underlyingPropertyName, "underlyingPropertyName");
        kotlin.jvm.internal.s.i(underlyingType, "underlyingType");
        this.f60899a = underlyingPropertyName;
        this.f60900b = underlyingType;
    }

    @Override // p40.q1
    public boolean a(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        return kotlin.jvm.internal.s.e(this.f60899a, name);
    }

    public final t50.f c() {
        return this.f60899a;
    }

    public final Type d() {
        return this.f60900b;
    }

    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f60899a + ", underlyingType=" + this.f60900b + ')';
    }
}
