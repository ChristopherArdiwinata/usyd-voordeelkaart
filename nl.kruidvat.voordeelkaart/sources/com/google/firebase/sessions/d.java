package com.google.firebase.sessions;

import android.content.Context;
import androidx.datastore.core.DataStore;
import com.google.firebase.sessions.b;
import javax.inject.Provider;
import p30.h;
import zw.SessionConfigs;

/* JADX INFO: compiled from: FirebaseSessionsComponent_MainModule_Companion_SessionConfigsDataStoreFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements yw.b<DataStore<SessionConfigs>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f20238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<h> f20239b;

    public d(Provider<Context> provider, Provider<h> provider2) {
        this.f20238a = provider;
        this.f20239b = provider2;
    }

    public static d a(Provider<Context> provider, Provider<h> provider2) {
        return new d(provider, provider2);
    }

    public static DataStore<SessionConfigs> c(Context context, h hVar) {
        return (DataStore) yw.d.d(b.InterfaceC0271b.INSTANCE.j(context, hVar));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DataStore<SessionConfigs> get() {
        return c(this.f20238a.get(), this.f20239b.get());
    }
}
