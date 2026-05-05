package xp;

import android.content.Context;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: compiled from: EventStoreModule.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    @Named("SQLITE_DB_NAME")
    static String a() {
        return "com.google.android.datatransport.events";
    }

    @Singleton
    @Named("PACKAGE_NAME")
    static String b(Context context) {
        return context.getPackageName();
    }

    @Named("SCHEMA_VERSION")
    static int c() {
        return v0.f87779d;
    }

    static e d() {
        return e.f87731a;
    }
}
