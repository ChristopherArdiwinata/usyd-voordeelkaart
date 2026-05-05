package qp;

import android.content.Context;
import javax.inject.Inject;

/* JADX INFO: compiled from: CreationContextFactory.java */
/* JADX INFO: loaded from: classes4.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f63575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zp.a f63576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zp.a f63577c;

    @Inject
    i(Context context, zp.a aVar, zp.a aVar2) {
        this.f63575a = context;
        this.f63576b = aVar;
        this.f63577c = aVar2;
    }

    h a(String str) {
        return h.a(this.f63575a, this.f63576b, this.f63577c, str);
    }
}
