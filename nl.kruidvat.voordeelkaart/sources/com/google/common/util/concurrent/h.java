package com.google.common.util.concurrent;

import java.lang.Thread;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: ThreadFactoryBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18690a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f18691b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f18692c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f18693d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ThreadFactory f18694e = null;

    /* JADX INFO: compiled from: ThreadFactoryBuilder.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThreadFactory f18695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f18696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AtomicLong f18697c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Boolean f18698d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Integer f18699e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f18700f;

        a(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool, Integer num, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f18695a = threadFactory;
            this.f18696b = str;
            this.f18697c = atomicLong;
            this.f18698d = bool;
            this.f18699e = num;
            this.f18700f = uncaughtExceptionHandler;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f18695a.newThread(runnable);
            Objects.requireNonNull(threadNewThread);
            String str = this.f18696b;
            if (str != null) {
                AtomicLong atomicLong = this.f18697c;
                Objects.requireNonNull(atomicLong);
                threadNewThread.setName(h.d(str, Long.valueOf(atomicLong.getAndIncrement())));
            }
            Boolean bool = this.f18698d;
            if (bool != null) {
                threadNewThread.setDaemon(bool.booleanValue());
            }
            Integer num = this.f18699e;
            if (num != null) {
                threadNewThread.setPriority(num.intValue());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f18700f;
            if (uncaughtExceptionHandler != null) {
                threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return threadNewThread;
        }
    }

    private static ThreadFactory c(h hVar) {
        String str = hVar.f18690a;
        Boolean bool = hVar.f18691b;
        Integer num = hVar.f18692c;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = hVar.f18693d;
        ThreadFactory threadFactoryDefaultThreadFactory = hVar.f18694e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        return new a(threadFactoryDefaultThreadFactory, str, str != null ? new AtomicLong(0L) : null, bool, num, uncaughtExceptionHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    public ThreadFactory b() {
        return c(this);
    }

    public h e(boolean z11) {
        this.f18691b = Boolean.valueOf(z11);
        return this;
    }

    public h f(String str) {
        d(str, 0);
        this.f18690a = str;
        return this;
    }
}
