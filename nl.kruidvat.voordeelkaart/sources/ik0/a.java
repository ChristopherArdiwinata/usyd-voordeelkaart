package ik0;

import java.io.IOException;
import ve0.c0;
import ve0.x;

/* JADX INFO: compiled from: ScalarRequestBodyConverter.java */
/* JADX INFO: loaded from: classes6.dex */
final class a<T> implements gk0.h<T, c0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final a<Object> f38581a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x f38582b = x.e("text/plain; charset=UTF-8");

    private a() {
    }

    @Override // gk0.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c0 convert(T t11) throws IOException {
        return c0.create(f38582b, String.valueOf(t11));
    }
}
