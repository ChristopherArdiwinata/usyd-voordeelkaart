package p40;

import java.util.List;
import java.util.Map;
import o60.j;

/* JADX INFO: compiled from: MultiFieldValueClassRepresentation.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i0<Type extends o60.j> extends q1<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<l30.s<t50.f, Type>> f60917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<t50.f, Type> f60918b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i0(List<? extends l30.s<t50.f, ? extends Type>> underlyingPropertyNamesToTypes) {
        super(null);
        kotlin.jvm.internal.s.i(underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.f60917a = underlyingPropertyNamesToTypes;
        this.f60918b = kotlin.collections.r0.s(c());
    }

    @Override // p40.q1
    public boolean a(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        return this.f60918b.containsKey(name);
    }

    public List<l30.s<t50.f, Type>> c() {
        return this.f60917a;
    }

    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + c() + ')';
    }
}
