package kotlin;

import ir.c;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l6.e;
import z30.a;

/* JADX INFO: renamed from: ix.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapUpdater.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lix/t0;", "a", "()Lix/t0;"}, k = 3, mv = {1, 9, 0})
public final class C2339y0 extends u implements a<C2324t0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f40386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C2262b f40387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f40388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ e f40389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ l6.u f40390f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2339y0(c cVar, C2262b c2262b, String str, e eVar, l6.u uVar) {
        super(0);
        this.f40386b = cVar;
        this.f40387c = c2262b;
        this.f40388d = str;
        this.f40389e = eVar;
        this.f40390f = uVar;
    }

    @Override // z30.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C2324t0 invoke() {
        return new C2324t0(this.f40386b, this.f40387c, this.f40388d, this.f40389e, this.f40390f);
    }
}
