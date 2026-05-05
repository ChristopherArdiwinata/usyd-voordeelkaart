package com.google.firebase.sessions;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.datastore.core.MultiProcessDataStoreFactory;
import com.adyen.threeds2.R;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.google.firebase.sessions.b;
import f70.k0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import mu.a0;
import mu.q;
import np.j;
import p30.h;
import ww.l;

/* JADX INFO: compiled from: FirebaseSessionsRegistrar.kt */
/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lmu/c;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "a", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {
    private static final a Companion = new a(null);

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final a0<Context> appContext;
    private static final a0<k0> backgroundDispatcher;
    private static final a0<k0> blockingDispatcher;
    private static final a0<com.google.firebase.f> firebaseApp;
    private static final a0<zv.e> firebaseInstallationsApi;
    private static final a0<b> firebaseSessionsComponent;
    private static final a0<j> transportFactory;

    /* JADX INFO: compiled from: FirebaseSessionsRegistrar.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;", "", "<init>", "()V", "", "LIBRARY_NAME", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        a0<Context> a0VarB = a0.b(Context.class);
        s.h(a0VarB, "unqualified(...)");
        appContext = a0VarB;
        a0<com.google.firebase.f> a0VarB2 = a0.b(com.google.firebase.f.class);
        s.h(a0VarB2, "unqualified(...)");
        firebaseApp = a0VarB2;
        a0<zv.e> a0VarB3 = a0.b(zv.e.class);
        s.h(a0VarB3, "unqualified(...)");
        firebaseInstallationsApi = a0VarB3;
        a0<k0> a0VarA = a0.a(du.a.class, k0.class);
        s.h(a0VarA, "qualified(...)");
        backgroundDispatcher = a0VarA;
        a0<k0> a0VarA2 = a0.a(du.b.class, k0.class);
        s.h(a0VarA2, "qualified(...)");
        blockingDispatcher = a0VarA2;
        a0<j> a0VarB4 = a0.b(j.class);
        s.h(a0VarB4, "unqualified(...)");
        transportFactory = a0VarB4;
        a0<b> a0VarB5 = a0.b(b.class);
        s.h(a0VarB5, "unqualified(...)");
        firebaseSessionsComponent = a0VarB5;
        try {
            MultiProcessDataStoreFactory.INSTANCE.getClass();
        } catch (NoClassDefFoundError unused) {
            Log.w("FirebaseSessions", "Your app is experiencing a known issue in the Android Gradle plugin, see https://issuetracker.google.com/328687152\n\nIt affects Java-only apps using AGP version 8.3.2 and under. To avoid the issue, either:\n\n1. Upgrade Android Gradle plugin to 8.4.0+\n   Follow the guide at https://developer.android.com/build/agp-upgrade-assistant\n\n2. Or, add the Kotlin plugin to your app\n   Follow the guide at https://developer.android.com/kotlin/add-kotlin\n\n3. Or, do the technical workaround described in https://issuetracker.google.com/issues/328687152#comment3");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l getComponents$lambda$0(mu.d dVar) {
        return ((b) dVar.g(firebaseSessionsComponent)).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b getComponents$lambda$1(mu.d dVar) {
        b.a aVarA = com.google.firebase.sessions.a.a();
        Object objG = dVar.g(appContext);
        s.h(objG, "get(...)");
        b.a aVarF = aVarA.f((Context) objG);
        Object objG2 = dVar.g(backgroundDispatcher);
        s.h(objG2, "get(...)");
        b.a aVarC = aVarF.c((h) objG2);
        Object objG3 = dVar.g(blockingDispatcher);
        s.h(objG3, "get(...)");
        b.a aVarD = aVarC.d((h) objG3);
        Object objG4 = dVar.g(firebaseApp);
        s.h(objG4, "get(...)");
        b.a aVarE = aVarD.e((com.google.firebase.f) objG4);
        Object objG5 = dVar.g(firebaseInstallationsApi);
        s.h(objG5, "get(...)");
        b.a aVarB = aVarE.b((zv.e) objG5);
        yv.b<j> bVarE = dVar.e(transportFactory);
        s.h(bVarE, "getProvider(...)");
        return aVarB.a(bVarE).build();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mu.c<? extends Object>> getComponents() {
        return u.q(mu.c.c(l.class).h(LIBRARY_NAME).b(q.l(firebaseSessionsComponent)).f(new mu.g() { // from class: ww.q
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return FirebaseSessionsRegistrar.getComponents$lambda$0(dVar);
            }
        }).e().d(), mu.c.c(b.class).h("fire-sessions-component").b(q.l(appContext)).b(q.l(backgroundDispatcher)).b(q.l(blockingDispatcher)).b(q.l(firebaseApp)).b(q.l(firebaseInstallationsApi)).b(q.n(transportFactory)).f(new mu.g() { // from class: ww.r
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return FirebaseSessionsRegistrar.getComponents$lambda$1(dVar);
            }
        }).d(), rw.h.b(LIBRARY_NAME, "3.0.4"));
    }
}
