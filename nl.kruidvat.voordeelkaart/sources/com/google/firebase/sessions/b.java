package com.google.firebase.sessions;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataMigration;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.MultiProcessDataStoreFactory;
import androidx.datastore.core.Serializer;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.adyen.threeds2.R;
import com.google.firebase.sessions.b;
import f70.o0;
import f70.p0;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import np.j;
import p30.h;
import ww.ApplicationInfo;
import ww.SessionData;
import ww.f0;
import ww.j0;
import ww.s0;
import ww.w0;
import ww.x0;
import ww.y0;
import ww.z0;
import z30.l;
import zw.SessionConfigs;
import zw.i;

/* JADX INFO: compiled from: FirebaseSessionsComponent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\ba\u0018\u00002\u00020\u0001:\u0002\u0007\u0003R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/google/firebase/sessions/b;", "", "Lww/l;", "b", "()Lww/l;", "firebaseSessions", "Lww/s0;", "a", "()Lww/s0;", "sharedSessionRepository", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b {

    /* JADX INFO: compiled from: FirebaseSessionsComponent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\u0006H'¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H'¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/google/firebase/sessions/b$a;", "", "Landroid/content/Context;", "appContext", "f", "(Landroid/content/Context;)Lcom/google/firebase/sessions/b$a;", "Lp30/h;", "backgroundDispatcher", "c", "(Lp30/h;)Lcom/google/firebase/sessions/b$a;", "blockingDispatcher", "d", "Lcom/google/firebase/f;", "firebaseApp", "e", "(Lcom/google/firebase/f;)Lcom/google/firebase/sessions/b$a;", "Lzv/e;", "firebaseInstallationsApi", "b", "(Lzv/e;)Lcom/google/firebase/sessions/b$a;", "Lyv/b;", "Lnp/j;", "transportFactoryProvider", "a", "(Lyv/b;)Lcom/google/firebase/sessions/b$a;", "Lcom/google/firebase/sessions/b;", "build", "()Lcom/google/firebase/sessions/b;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface a {
        a a(yv.b<j> transportFactoryProvider);

        a b(zv.e firebaseInstallationsApi);

        b build();

        a c(@du.a h backgroundDispatcher);

        a d(@du.b h blockingDispatcher);

        a e(com.google.firebase.f firebaseApp);

        a f(Context appContext);
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FirebaseSessionsComponent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/firebase/sessions/b$b;", "", "a", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface InterfaceC0271b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = Companion.f20236a;

        /* JADX INFO: renamed from: com.google.firebase.sessions.b$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: FirebaseSessionsComponent.kt */
        @Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jc\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b$\u0010%J'\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00112\u0006\u0010'\u001a\u00020&2\b\b\u0001\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b+\u0010,J/\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u00112\u0006\u0010'\u001a\u00020&2\b\b\u0001\u0010)\u001a\u00020(2\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/google/firebase/sessions/b$b$a;", "", "<init>", "()V", "T", "Landroidx/datastore/core/Serializer;", "serializer", "Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;", "corruptionHandler", "", "Landroidx/datastore/core/DataMigration;", "migrations", "Lf70/o0;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Landroidx/datastore/core/DataStore;", "f", "(Landroidx/datastore/core/Serializer;Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;Ljava/util/List;Lf70/o0;Lz30/a;)Landroidx/datastore/core/DataStore;", "", "h", "()Z", "dataStoreFile", "Ll30/j0;", "i", "(Ljava/io/File;)V", "Lww/w0;", "p", "()Lww/w0;", "Lww/y0;", "q", "()Lww/y0;", "Lcom/google/firebase/f;", "firebaseApp", "Lww/b;", "e", "(Lcom/google/firebase/f;)Lww/b;", "Landroid/content/Context;", "appContext", "Lp30/h;", "blockingDispatcher", "Lzw/h;", "j", "(Landroid/content/Context;Lp30/h;)Landroidx/datastore/core/DataStore;", "Lww/f0;", "sessionDataSerializer", "Lww/e0;", "m", "(Landroid/content/Context;Lp30/h;Lww/f0;)Landroidx/datastore/core/DataStore;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f20236a = new Companion();

            private Companion() {
            }

            private final <T> DataStore<T> f(Serializer<T> serializer, ReplaceFileCorruptionHandler<T> corruptionHandler, List<? extends DataMigration<T>> migrations, o0 scope, z30.a<? extends File> produceFile) {
                return h() ? MultiProcessDataStoreFactory.INSTANCE.create(serializer, corruptionHandler, migrations, scope, produceFile) : DataStoreFactory.INSTANCE.create(serializer, corruptionHandler, migrations, scope, produceFile);
            }

            static /* synthetic */ DataStore g(Companion companion, Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List list, o0 o0Var, z30.a aVar, int i11, Object obj) {
                if ((i11 & 4) != 0) {
                    list = u.n();
                }
                return companion.f(serializer, replaceFileCorruptionHandler, list, o0Var, aVar);
            }

            private final boolean h() {
                try {
                    System.loadLibrary("datastore_shared_counter");
                    return true;
                } catch (SecurityException | UnsatisfiedLinkError unused) {
                    return false;
                }
            }

            private final void i(File dataStoreFile) throws IOException {
                File parentFile = dataStoreFile.getParentFile();
                if (parentFile == null) {
                    return;
                }
                if (parentFile.exists() && !parentFile.isDirectory() && s.e(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                    throw new IOException("Failed to delete conflicting file: " + parentFile);
                }
                if (parentFile.isDirectory()) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                        return;
                    } catch (Exception e11) {
                        throw new IOException("Failed to create directory: " + parentFile, e11);
                    }
                }
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                throw new IOException("Failed to create directory: " + parentFile);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final SessionConfigs k(CorruptionException ex2) {
                s.i(ex2, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", ex2);
                return i.f93665a.getDefaultValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final File l(Context context) throws IOException {
                File fileA = w7.a.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                f20236a.i(fileA);
                return fileA;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final SessionData n(f0 f0Var, CorruptionException ex2) {
                s.i(ex2, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", ex2);
                return f0Var.getDefaultValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final File o(Context context) throws IOException {
                File fileA = w7.a.a(context, "firebaseSessions/sessionDataStore.data");
                f20236a.i(fileA);
                return fileA;
            }

            @Singleton
            public final ApplicationInfo e(com.google.firebase.f firebaseApp) {
                s.i(firebaseApp, "firebaseApp");
                return j0.f84797a.b(firebaseApp);
            }

            @Singleton
            public final DataStore<SessionConfigs> j(final Context appContext, @du.b h blockingDispatcher) {
                s.i(appContext, "appContext");
                s.i(blockingDispatcher, "blockingDispatcher");
                return g(this, i.f93665a, new ReplaceFileCorruptionHandler(new l() { // from class: ww.m
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b.InterfaceC0271b.Companion.k((CorruptionException) obj);
                    }
                }), null, p0.a(blockingDispatcher), new z30.a() { // from class: ww.n
                    @Override // z30.a
                    public final Object invoke() {
                        return b.InterfaceC0271b.Companion.l(appContext);
                    }
                }, 4, null);
            }

            @Singleton
            public final DataStore<SessionData> m(final Context appContext, @du.b h blockingDispatcher, final f0 sessionDataSerializer) {
                s.i(appContext, "appContext");
                s.i(blockingDispatcher, "blockingDispatcher");
                s.i(sessionDataSerializer, "sessionDataSerializer");
                return g(this, sessionDataSerializer, new ReplaceFileCorruptionHandler(new l() { // from class: ww.o
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b.InterfaceC0271b.Companion.n(sessionDataSerializer, (CorruptionException) obj);
                    }
                }), null, p0.a(blockingDispatcher), new z30.a() { // from class: ww.p
                    @Override // z30.a
                    public final Object invoke() {
                        return b.InterfaceC0271b.Companion.o(appContext);
                    }
                }, 4, null);
            }

            @Singleton
            public final w0 p() {
                return x0.f84912a;
            }

            @Singleton
            public final y0 q() {
                return z0.f84915a;
            }
        }
    }

    s0 a();

    ww.l b();
}
