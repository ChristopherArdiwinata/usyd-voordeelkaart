package com.google.common.util.concurrent;

import dt.m;
import dt.o;
import dt.p;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public class CycleDetectingLockFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap<Class<? extends Enum<?>>, Map<? extends Enum<?>, c>> f18680a = new p().h().f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e f18681b = new e(CycleDetectingLockFactory.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal<List<c>> f18682c = new a();

    public static final class PotentialDeadlockException extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f18683c;

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            StringBuilder sb2 = new StringBuilder(message);
            for (Throwable cause = this.f18683c; cause != null; cause = cause.getCause()) {
                sb2.append(", ");
                sb2.append(cause.getMessage());
            }
            return sb2.toString();
        }
    }

    class a extends ThreadLocal<List<c>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<c> initialValue() {
            return o.h(3);
        }
    }

    private static class b extends IllegalStateException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final StackTraceElement[] f18684a = new StackTraceElement[0];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final m<String> f18685b = m.q(CycleDetectingLockFactory.class.getName(), b.class.getName(), c.class.getName());
    }

    private static final class c {
    }
}
