package com.google.firebase.sessions;

import com.google.firebase.sessions.b;
import javax.inject.Provider;
import ww.ApplicationInfo;

/* JADX INFO: compiled from: FirebaseSessionsComponent_MainModule_Companion_ApplicationInfoFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements yw.b<ApplicationInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<com.google.firebase.f> f20237a;

    public c(Provider<com.google.firebase.f> provider) {
        this.f20237a = provider;
    }

    public static ApplicationInfo a(com.google.firebase.f fVar) {
        return (ApplicationInfo) yw.d.d(b.InterfaceC0271b.INSTANCE.e(fVar));
    }

    public static c b(Provider<com.google.firebase.f> provider) {
        return new c(provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ApplicationInfo get() {
        return a(this.f20237a.get());
    }
}
