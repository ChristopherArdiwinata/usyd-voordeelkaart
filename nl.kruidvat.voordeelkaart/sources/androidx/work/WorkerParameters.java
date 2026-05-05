package androidx.work;

import android.net.Network;
import android.net.Uri;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p30.h;
import ra.h0;
import ra.l;
import ra.u0;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f8639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f8640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f8641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f8642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Executor f8644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f8645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private bb.b f8646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u0 f8647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private h0 f8648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private l f8649k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f8650l;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<String> f8651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<Uri> f8652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Network f8653c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.f8651a = list;
            this.f8652b = list;
        }
    }

    public WorkerParameters(UUID uuid, b bVar, Collection<String> collection, a aVar, int i11, int i12, Executor executor, h hVar, bb.b bVar2, u0 u0Var, h0 h0Var, l lVar) {
        this.f8639a = uuid;
        this.f8640b = bVar;
        this.f8641c = new HashSet(collection);
        this.f8642d = aVar;
        this.f8643e = i11;
        this.f8650l = i12;
        this.f8644f = executor;
        this.f8645g = hVar;
        this.f8646h = bVar2;
        this.f8647i = u0Var;
        this.f8648j = h0Var;
        this.f8649k = lVar;
    }

    public Executor a() {
        return this.f8644f;
    }

    public l b() {
        return this.f8649k;
    }

    public UUID c() {
        return this.f8639a;
    }

    public b d() {
        return this.f8640b;
    }

    public int e() {
        return this.f8643e;
    }

    public Set<String> f() {
        return this.f8641c;
    }

    public bb.b g() {
        return this.f8646h;
    }

    public h h() {
        return this.f8645g;
    }

    public u0 i() {
        return this.f8647i;
    }
}
