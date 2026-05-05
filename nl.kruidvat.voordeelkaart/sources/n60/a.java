package n60;

import java.util.List;
import k60.s1;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: TypeAttributeTranslators.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<s1> f51497a;

    /* JADX WARN: Multi-variable type inference failed */
    public a(List<? extends s1> translators) {
        s.i(translators, "translators");
        this.f51497a = translators;
    }

    public final List<s1> a() {
        return this.f51497a;
    }
}
