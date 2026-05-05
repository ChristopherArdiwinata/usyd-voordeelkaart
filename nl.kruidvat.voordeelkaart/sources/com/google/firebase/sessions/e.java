package com.google.firebase.sessions;

import android.content.Context;
import androidx.datastore.core.DataStore;
import com.google.firebase.sessions.b;
import javax.inject.Provider;
import p30.h;
import ww.SessionData;
import ww.f0;

/* JADX INFO: compiled from: FirebaseSessionsComponent_MainModule_Companion_SessionDataStoreFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements yw.b<DataStore<SessionData>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f20240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<h> f20241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<f0> f20242c;

    public e(Provider<Context> provider, Provider<h> provider2, Provider<f0> provider3) {
        this.f20240a = provider;
        this.f20241b = provider2;
        this.f20242c = provider3;
    }

    public static e a(Provider<Context> provider, Provider<h> provider2, Provider<f0> provider3) {
        return new e(provider, provider2, provider3);
    }

    public static DataStore<SessionData> c(Context context, h hVar, f0 f0Var) {
        return (DataStore) yw.d.d(b.InterfaceC0271b.INSTANCE.m(context, hVar, f0Var));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DataStore<SessionData> get() {
        return c(this.f20240a.get(), this.f20241b.get(), this.f20242c.get());
    }
}
