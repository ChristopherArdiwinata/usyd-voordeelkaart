package com.google.android.play.core.integrity;

import android.content.Context;
import at.z;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements at.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final at.p f18645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final at.p f18646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final at.p f18647c;

    public j(at.p pVar, at.p pVar2, at.p pVar3, at.p pVar4) {
        this.f18645a = pVar;
        this.f18646b = pVar2;
        this.f18647c = pVar3;
    }

    @Override // at.p
    public final /* bridge */ /* synthetic */ Object a() {
        return new h((Context) this.f18645a.a(), (z) this.f18646b.a(), ((p) this.f18647c).a(), new q());
    }
}
