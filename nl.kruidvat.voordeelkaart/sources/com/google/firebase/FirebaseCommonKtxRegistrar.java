package com.google.firebase;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.firebase.components.ComponentRegistrar;
import f70.k0;
import f70.t1;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import mu.a0;
import mu.q;

/* JADX INFO: compiled from: Firebase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lmu/c;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements mu.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a<T> f18943a = new a<>();

        @Override // mu.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final k0 a(mu.d dVar) {
            Object objG = dVar.g(a0.a(du.a.class, Executor.class));
            s.h(objG, "get(...)");
            return t1.b((Executor) objG);
        }
    }

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements mu.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b<T> f18944a = new b<>();

        @Override // mu.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final k0 a(mu.d dVar) {
            Object objG = dVar.g(a0.a(du.c.class, Executor.class));
            s.h(objG, "get(...)");
            return t1.b((Executor) objG);
        }
    }

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c<T> implements mu.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c<T> f18945a = new c<>();

        @Override // mu.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final k0 a(mu.d dVar) {
            Object objG = dVar.g(a0.a(du.b.class, Executor.class));
            s.h(objG, "get(...)");
            return t1.b((Executor) objG);
        }
    }

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d<T> implements mu.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d<T> f18946a = new d<>();

        @Override // mu.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final k0 a(mu.d dVar) {
            Object objG = dVar.g(a0.a(du.d.class, Executor.class));
            s.h(objG, "get(...)");
            return t1.b((Executor) objG);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mu.c<?>> getComponents() {
        mu.c cVarD = mu.c.e(a0.a(du.a.class, k0.class)).b(q.l(a0.a(du.a.class, Executor.class))).f(a.f18943a).d();
        s.h(cVarD, "build(...)");
        mu.c cVarD2 = mu.c.e(a0.a(du.c.class, k0.class)).b(q.l(a0.a(du.c.class, Executor.class))).f(b.f18944a).d();
        s.h(cVarD2, "build(...)");
        mu.c cVarD3 = mu.c.e(a0.a(du.b.class, k0.class)).b(q.l(a0.a(du.b.class, Executor.class))).f(c.f18945a).d();
        s.h(cVarD3, "build(...)");
        mu.c cVarD4 = mu.c.e(a0.a(du.d.class, k0.class)).b(q.l(a0.a(du.d.class, Executor.class))).f(d.f18946a).d();
        s.h(cVarD4, "build(...)");
        return u.q(cVarD, cVarD2, cVarD3, cVarD4);
    }
}
