package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface p {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final p f15590w = new u();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final p f15591z = new n();
    public static final p G = new h("continue");
    public static final p I = new h("break");
    public static final p J = new h("return");
    public static final p K = new g(Boolean.TRUE);
    public static final p O = new g(Boolean.FALSE);
    public static final p P = new t("");

    String e();

    Boolean f();

    Double g();

    Iterator h();

    p l();

    p m(String str, t4 t4Var, List list);
}
