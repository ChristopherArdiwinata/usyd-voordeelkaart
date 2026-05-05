package vv;

import com.adyen.threeds2.R;
import f70.e1;
import f70.t1;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import kotlin.Metadata;

/* JADX INFO: compiled from: BackgroundQueue.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0002\t\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lvv/j;", "", "<init>", "()V", "Ljava/lang/Runnable;", "runnable", "Ll30/j0;", "c", "(Ljava/lang/Runnable;)V", "b", "Lvv/j$b;", "a", "Lvv/j$b;", "state", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f81996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f81997d;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b state = new b.C1225b();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BackgroundQueue.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lvv/j$b;", "", "b", "a", "Lvv/j$b$a;", "Lvv/j$b$b;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    interface b {

        /* JADX INFO: compiled from: BackgroundQueue.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lvv/j$b$a;", "Lvv/j$b;", "<init>", "()V", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f81999a = new a();

            private a() {
            }
        }

        /* JADX INFO: renamed from: vv.j$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BackgroundQueue.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lvv/j$b$b;", "Lvv/j$b;", "<init>", "()V", "Ljava/util/concurrent/Semaphore;", "a", "Ljava/util/concurrent/Semaphore;", "()Ljava/util/concurrent/Semaphore;", "completedTasks", "", "b", "I", "()I", "c", "(I)V", "taskCount", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1225b implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final Semaphore completedTasks = new Semaphore(0);

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private int taskCount;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Semaphore getCompletedTasks() {
                return this.completedTasks;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getTaskCount() {
                return this.taskCount;
            }

            public final void c(int i11) {
                this.taskCount = i11;
            }
        }
    }

    static {
        int iF = f40.k.f(Runtime.getRuntime().availableProcessors(), 2);
        f81996c = iF;
        f81997d = t1.a(e1.b().V1(iF, "firestore.BackgroundQueue"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Runnable runnable, b bVar) {
        try {
            runnable.run();
        } finally {
            ((b.C1225b) bVar).getCompletedTasks().release();
        }
    }

    public final void b() {
        b bVar = this.state;
        if (!(bVar instanceof b.C1225b)) {
            throw new IllegalStateException("drain() may not be called more than once");
        }
        this.state = b.a.f81999a;
        b.C1225b c1225b = (b.C1225b) bVar;
        c1225b.getCompletedTasks().acquire(c1225b.getTaskCount());
    }

    public final void c(final Runnable runnable) {
        kotlin.jvm.internal.s.i(runnable, "runnable");
        final b bVar = this.state;
        if (!(bVar instanceof b.C1225b)) {
            throw new IllegalStateException("submit() may not be called after drain()");
        }
        b.C1225b c1225b = (b.C1225b) bVar;
        c1225b.c(c1225b.getTaskCount() + 1);
        f81997d.execute(new Runnable() { // from class: vv.i
            @Override // java.lang.Runnable
            public final void run() {
                j.d(runnable, bVar);
            }
        });
    }
}
