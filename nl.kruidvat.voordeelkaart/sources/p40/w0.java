package p40;

import java.util.List;
import k60.d2;

/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f60969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d2> f60970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w0 f60971c;

    /* JADX WARN: Multi-variable type inference failed */
    public w0(i classifierDescriptor, List<? extends d2> arguments, w0 w0Var) {
        kotlin.jvm.internal.s.i(classifierDescriptor, "classifierDescriptor");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        this.f60969a = classifierDescriptor;
        this.f60970b = arguments;
        this.f60971c = w0Var;
    }

    public final List<d2> a() {
        return this.f60970b;
    }

    public final i b() {
        return this.f60969a;
    }

    public final w0 c() {
        return this.f60971c;
    }
}
