package u9;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.util.Log;
import com.adyen.threeds2.R;
import f70.b2;
import f70.k0;
import f70.o0;
import f70.p0;
import f70.t1;
import f70.w2;
import ga.d;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import l30.j0;
import p30.h;

/* JADX INFO: compiled from: RoomDatabase.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0013\b&\u0018\u0000 %2\u00020\u0001:\u0006\\R\u000bU5YB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J#\u0010\u000b\u001a\u00020\u00042\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u001a\u0010\u0017\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u001a\u0010\u0017\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\b\u0012\u0004\u0012\u00020\u00160\u0014H\u0017¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\rH\u0015¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0015¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H$¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020*H\u0000¢\u0006\u0004\b-\u0010,J)\u0010.\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u00180\u0014H\u0015¢\u0006\u0004\b.\u0010/J)\u00100\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00180\u0014H\u0015¢\u0006\u0004\b0\u0010/J\u001d\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u001501H\u0017¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\b01H\u0017¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\u0004H\u0017¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0004H\u0017¢\u0006\u0004\b6\u0010\u0003JB\u0010>\u001a\u00028\u0000\"\u0004\b\u0000\u001072\u0006\u00109\u001a\u0002082\"\u0010=\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020;\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000<\u0012\u0006\u0012\u0004\u0018\u00010\u00010:H\u0080@¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u000208H\u0000¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0004H\u0017¢\u0006\u0004\bB\u0010\u0003J\u000f\u0010C\u001a\u00020\u0004H\u0017¢\u0006\u0004\bC\u0010\u0003J\u000f\u0010D\u001a\u00020\u0004H\u0017¢\u0006\u0004\bD\u0010\u0003J\u0017\u0010G\u001a\u00020\u00042\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ#\u0010K\u001a\u00028\u0000\"\u0004\b\u0000\u0010I2\f\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000JH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u00042\u0006\u0010N\u001a\u00020MH\u0005¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u000208H\u0016¢\u0006\u0004\bQ\u0010AR\u0016\u0010T\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010[\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0016\u0010_\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010^R\u0016\u0010a\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u0010`R\u001a\u0010f\u001a\u00020b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u0010c\u001a\u0004\bd\u0010eR\u0016\u0010h\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020n0m8G¢\u0006\f\n\u0004\b\u001c\u0010o\u001a\u0004\bp\u0010qR$\u0010v\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0004\u0012\u00020\u00010s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\"\u0010z\u001a\u0002088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010g\u001a\u0004\bw\u0010A\"\u0004\bx\u0010yR\u0014\u0010}\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0014\u0010\u007f\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b~\u0010&R0\u0010\u0081\u0001\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00180\u00148@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010/R\u0013\u0010\u0083\u0001\u001a\u0002088G¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010AR\u0016\u0010\u0085\u0001\u001a\u0002088@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010A¨\u0006\u0086\u0001"}, d2 = {"Lu9/t;", "", "<init>", "()V", "Ll30/j0;", "M", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "I", "Lg40/d;", "kclass", "converter", "e", "(Lg40/d;Ljava/lang/Object;)V", "Lu9/c;", "configuration", "G", "(Lu9/c;)V", "Lu9/p;", "l", "(Lu9/c;)Lu9/p;", "", "Ljava/lang/Class;", "Ly9/a;", "autoMigrationSpecs", "", "Ly9/b;", "r", "(Ljava/util/Map;)Ljava/util/List;", "j", "config", "Lga/d;", "o", "(Lu9/c;)Lga/d;", "Lu9/y;", "n", "()Lu9/y;", "Landroidx/room/c;", "m", "()Landroidx/room/c;", "Lf70/o0;", "t", "()Lf70/o0;", "Lp30/h;", "w", "()Lp30/h;", "C", "B", "()Ljava/util/Map;", "z", "", "y", "()Ljava/util/Set;", "x", "f", "g", "R", "", "isReadOnly", "Lkotlin/Function2;", "Lu9/d0;", "Lkotlin/coroutines/Continuation;", "block", "Q", "(ZLz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "()Z", "h", "p", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "Ljava/lang/Runnable;", "body", "O", "(Ljava/lang/Runnable;)V", "V", "Ljava/util/concurrent/Callable;", "N", "(Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "Lfa/b;", "connection", "J", "(Lfa/b;)V", "F", "a", "Lf70/o0;", "coroutineScope", "b", "Lp30/h;", "transactionContext", "Ljava/util/concurrent/Executor;", "c", "Ljava/util/concurrent/Executor;", "internalQueryExecutor", "d", "internalTransactionExecutor", "Lu9/p;", "connectionManager", "Landroidx/room/c;", "internalTracker", "Lv9/a;", "Lv9/a;", "s", "()Lv9/a;", "closeBarrier", "Z", "allowMainThreadQueries", "Lz9/b;", "i", "Lz9/b;", "autoCloser", "Ljava/lang/ThreadLocal;", "", "Ljava/lang/ThreadLocal;", "getSuspendingTransactionId", "()Ljava/lang/ThreadLocal;", "suspendingTransactionId", "", "k", "Ljava/util/Map;", "typeConverters", m20.a.f49006c, "setUseTempTrackingTable$room_runtime_release", "(Z)V", "useTempTrackingTable", "v", "()Lga/d;", "openHelper", "u", "invalidationTracker", "A", "requiredTypeConverterClassesMap", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "isOpenInternal", "K", "isMainThread", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private o0 coroutineScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private p30.h transactionContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Executor internalQueryExecutor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Executor internalTransactionExecutor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private p connectionManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private androidx.room.c internalTracker;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean allowMainThreadQueries;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private z9.b autoCloser;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final v9.a closeBarrier = new v9.a(new g(this));

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Map<g40.d<?>, Object> typeConverters = new LinkedHashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private boolean useTempTrackingTable = true;

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B)\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010\"\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010'R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001f0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0018\u00105\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010PR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020T0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010,R\u0016\u0010X\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u00107R\u0016\u0010Z\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u00107R\u0016\u0010\\\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u00107R\u0018\u0010^\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010(R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u001e\u0010g\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u00107¨\u0006r"}, d2 = {"Lu9/t$a;", "Lu9/t;", "T", "", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "klass", "", "name", "<init>", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V", "Lga/d$c;", "factory", "f", "(Lga/d$c;)Lu9/t$a;", "", "Ly9/b;", "migrations", "b", "([Ly9/b;)Lu9/t$a;", "c", "()Lu9/t$a;", "Ljava/util/concurrent/Executor;", "executor", "g", "(Ljava/util/concurrent/Executor;)Lu9/t$a;", "", "dropAllTables", "e", "(Z)Lu9/t$a;", "Lu9/t$b;", "callback", "a", "(Lu9/t$b;)Lu9/t$a;", "d", "()Lu9/t;", "Lg40/d;", "Lg40/d;", "Landroid/content/Context;", "Ljava/lang/String;", "Lkotlin/Function0;", "Lz30/a;", "", "Ljava/util/List;", "callbacks", "typeConverters", "Ljava/util/concurrent/Executor;", "queryExecutor", "h", "transactionExecutor", "i", "Lga/d$c;", "supportOpenHelperFactory", "j", "Z", "allowMainThreadQueries", "Lu9/t$d;", "k", "Lu9/t$d;", "journalMode", "Landroid/content/Intent;", "l", "Landroid/content/Intent;", "multiInstanceInvalidationIntent", "", "m", "J", "autoCloseTimeout", "Ljava/util/concurrent/TimeUnit;", "n", "Ljava/util/concurrent/TimeUnit;", "autoCloseTimeUnit", "Lu9/t$e;", "o", "Lu9/t$e;", "migrationContainer", "", "", "p", "Ljava/util/Set;", "migrationsNotRequiredFrom", "q", "migrationStartAndEndVersions", "Ly9/a;", "r", "autoMigrationSpecs", "s", "requireMigration", "t", "allowDestructiveMigrationOnDowngrade", "u", "allowDestructiveMigrationForAllTables", "v", "copyFromAssetPath", "Ljava/io/File;", "w", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "x", "Ljava/util/concurrent/Callable;", "copyFromInputStream", "Lfa/c;", "y", "Lfa/c;", "driver", "Lp30/h;", "z", "Lp30/h;", "queryCoroutineContext", "A", "inMemoryTrackingTableMode", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static class a<T extends t> {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        private boolean inMemoryTrackingTableMode;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final g40.d<T> klass;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final z30.a<T> factory;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final List<b> callbacks;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final List<Object> typeConverters;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private Executor queryExecutor;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private Executor transactionExecutor;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private d.c supportOpenHelperFactory;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private boolean allowMainThreadQueries;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private d journalMode;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private Intent multiInstanceInvalidationIntent;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private long autoCloseTimeout;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private TimeUnit autoCloseTimeUnit;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final e migrationContainer;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private Set<Integer> migrationsNotRequiredFrom;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final Set<Integer> migrationStartAndEndVersions;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private final List<y9.a> autoMigrationSpecs;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private boolean requireMigration;

        /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
        private boolean allowDestructiveMigrationOnDowngrade;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private boolean allowDestructiveMigrationForAllTables;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private String copyFromAssetPath;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private File copyFromFile;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private Callable<InputStream> copyFromInputStream;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private fa.c driver;

        /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
        private p30.h queryCoroutineContext;

        public a(Context context, Class<T> klass, String str) {
            kotlin.jvm.internal.s.i(context, "context");
            kotlin.jvm.internal.s.i(klass, "klass");
            this.callbacks = new ArrayList();
            this.typeConverters = new ArrayList();
            this.journalMode = d.AUTOMATIC;
            this.autoCloseTimeout = -1L;
            this.migrationContainer = new e();
            this.migrationsNotRequiredFrom = new LinkedHashSet();
            this.migrationStartAndEndVersions = new LinkedHashSet();
            this.autoMigrationSpecs = new ArrayList();
            this.requireMigration = true;
            this.inMemoryTrackingTableMode = true;
            this.klass = y30.a.e(klass);
            this.context = context;
            this.name = str;
            this.factory = null;
        }

        public a<T> a(b callback) {
            kotlin.jvm.internal.s.i(callback, "callback");
            this.callbacks.add(callback);
            return this;
        }

        public a<T> b(y9.b... migrations) {
            kotlin.jvm.internal.s.i(migrations, "migrations");
            for (y9.b bVar : migrations) {
                this.migrationStartAndEndVersions.add(Integer.valueOf(bVar.startVersion));
                this.migrationStartAndEndVersions.add(Integer.valueOf(bVar.endVersion));
            }
            this.migrationContainer.b((y9.b[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        public a<T> c() {
            this.allowMainThreadQueries = true;
            return this;
        }

        public T d() {
            d.c mVar;
            d.c cVar;
            T tInvoke;
            Executor executor = this.queryExecutor;
            if (executor == null && this.transactionExecutor == null) {
                Executor executorF = n0.c.f();
                this.transactionExecutor = executorF;
                this.queryExecutor = executorF;
            } else if (executor != null && this.transactionExecutor == null) {
                this.transactionExecutor = executor;
            } else if (executor == null) {
                this.queryExecutor = this.transactionExecutor;
            }
            u.b(this.migrationStartAndEndVersions, this.migrationsNotRequiredFrom);
            fa.c cVar2 = this.driver;
            if (cVar2 == null && this.supportOpenHelperFactory == null) {
                mVar = new ha.i();
            } else if (cVar2 == null) {
                mVar = this.supportOpenHelperFactory;
            } else {
                if (this.supportOpenHelperFactory != null) {
                    throw new IllegalArgumentException("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
                }
                mVar = null;
            }
            boolean z11 = this.autoCloseTimeout > 0;
            boolean z12 = (this.copyFromAssetPath == null && this.copyFromFile == null && this.copyFromInputStream == null) ? false : true;
            if (mVar != null) {
                if (z11) {
                    if (this.name == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j11 = this.autoCloseTimeout;
                    TimeUnit timeUnit = this.autoCloseTimeUnit;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    mVar = new z9.k(mVar, new z9.b(j11, timeUnit, null, 4, null));
                }
                if (z12) {
                    if (this.name == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    String str = this.copyFromAssetPath;
                    int i11 = str == null ? 0 : 1;
                    File file = this.copyFromFile;
                    int i12 = file == null ? 0 : 1;
                    Callable<InputStream> callable = this.copyFromInputStream;
                    if (i11 + i12 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    mVar = new z9.m(str, file, callable, mVar);
                }
                cVar = mVar;
            } else {
                cVar = null;
            }
            if (cVar == null) {
                if (z11) {
                    throw new IllegalArgumentException("Auto Closing Database is not supported when an SQLiteDriver is configured.");
                }
                if (z12) {
                    throw new IllegalArgumentException("Pre-Package Database is not supported when an SQLiteDriver is configured.");
                }
            }
            Context context = this.context;
            String str2 = this.name;
            e eVar = this.migrationContainer;
            List<b> list = this.callbacks;
            boolean z13 = this.allowMainThreadQueries;
            d dVarB = this.journalMode.b(context);
            Executor executor2 = this.queryExecutor;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor3 = this.transactionExecutor;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            c cVar3 = new c(context, str2, cVar, eVar, list, z13, dVarB, executor2, executor3, this.multiInstanceInvalidationIntent, this.requireMigration, this.allowDestructiveMigrationOnDowngrade, this.migrationsNotRequiredFrom, this.copyFromAssetPath, this.copyFromFile, this.copyFromInputStream, null, this.typeConverters, this.autoMigrationSpecs, this.allowDestructiveMigrationForAllTables, this.driver, this.queryCoroutineContext);
            cVar3.f(this.inMemoryTrackingTableMode);
            z30.a<T> aVar = this.factory;
            if (aVar == null || (tInvoke = aVar.invoke()) == null) {
                tInvoke = (T) aa.f.b(y30.a.b(this.klass), null, 2, null);
            }
            tInvoke.G(cVar3);
            return tInvoke;
        }

        public final a<T> e(boolean dropAllTables) {
            this.requireMigration = false;
            this.allowDestructiveMigrationOnDowngrade = true;
            this.allowDestructiveMigrationForAllTables = dropAllTables;
            return this;
        }

        public a<T> f(d.c factory) {
            this.supportOpenHelperFactory = factory;
            return this;
        }

        public a<T> g(Executor executor) {
            kotlin.jvm.internal.s.i(executor, "executor");
            if (this.queryCoroutineContext != null) {
                throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            }
            this.queryExecutor = executor;
            return this;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lu9/t$b;", "", "<init>", "()V", "Lga/c;", "db", "Ll30/j0;", "b", "(Lga/c;)V", "Lfa/b;", "connection", "a", "(Lfa/b;)V", "d", "c", "f", "e", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class b {
        public void a(fa.b connection) {
            kotlin.jvm.internal.s.i(connection, "connection");
            if (connection instanceof x9.a) {
                b(((x9.a) connection).getDb());
            }
        }

        public void b(ga.c db2) {
            kotlin.jvm.internal.s.i(db2, "db");
        }

        public void c(fa.b connection) {
            kotlin.jvm.internal.s.i(connection, "connection");
            if (connection instanceof x9.a) {
                d(((x9.a) connection).getDb());
            }
        }

        public void d(ga.c db2) {
            kotlin.jvm.internal.s.i(db2, "db");
        }

        public void e(fa.b connection) {
            kotlin.jvm.internal.s.i(connection, "connection");
            if (connection instanceof x9.a) {
                f(((x9.a) connection).getDb());
            }
        }

        public void f(ga.c db2) {
            kotlin.jvm.internal.s.i(db2, "db");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lu9/t$d;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Lu9/t$d;", "AUTOMATIC", "TRUNCATE", "WRITE_AHEAD_LOGGING", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d AUTOMATIC = new d("AUTOMATIC", 0);
        public static final d TRUNCATE = new d("TRUNCATE", 1);
        public static final d WRITE_AHEAD_LOGGING = new d("WRITE_AHEAD_LOGGING", 2);

        static {
            d[] dVarArrA = a();
            $VALUES = dVarArrA;
            $ENTRIES = r30.b.a(dVarArrA);
        }

        private d(String str, int i11) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{AUTOMATIC, TRUNCATE, WRITE_AHEAD_LOGGING};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        public final d b(Context context) {
            kotlin.jvm.internal.s.i(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0019\u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0018\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001b\u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0018\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u001b\u0010\u001aR,\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001e¨\u0006\u001f"}, d2 = {"Lu9/t$e;", "", "<init>", "()V", "", "Ly9/b;", "migrations", "Ll30/j0;", "b", "([Ly9/b;)V", "migration", "a", "(Ly9/b;)V", "", "", "d", "()Ljava/util/Map;", "startVersion", "endVersion", "", "c", "(II)Z", "migrationStart", "Ll30/s;", "", "f", "(I)Ll30/s;", "e", "", "Ljava/util/TreeMap;", "Ljava/util/Map;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Map<Integer, TreeMap<Integer, y9.b>> migrations = new LinkedHashMap();

        public final void a(y9.b migration) {
            kotlin.jvm.internal.s.i(migration, "migration");
            int i11 = migration.startVersion;
            int i12 = migration.endVersion;
            Map<Integer, TreeMap<Integer, y9.b>> map = this.migrations;
            Integer numValueOf = Integer.valueOf(i11);
            TreeMap<Integer, y9.b> treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                map.put(numValueOf, treeMap);
            }
            TreeMap<Integer, y9.b> treeMap2 = treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i12))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i12)) + " with " + migration);
            }
            treeMap2.put(Integer.valueOf(i12), migration);
        }

        public void b(y9.b... migrations) {
            kotlin.jvm.internal.s.i(migrations, "migrations");
            for (y9.b bVar : migrations) {
                a(bVar);
            }
        }

        public final boolean c(int startVersion, int endVersion) {
            return aa.h.a(this, startVersion, endVersion);
        }

        public Map<Integer, Map<Integer, y9.b>> d() {
            return this.migrations;
        }

        public final l30.s<Map<Integer, y9.b>, Iterable<Integer>> e(int migrationStart) {
            TreeMap<Integer, y9.b> treeMap = this.migrations.get(Integer.valueOf(migrationStart));
            if (treeMap == null) {
                return null;
            }
            return l30.z.a(treeMap, treeMap.descendingKeySet());
        }

        public final l30.s<Map<Integer, y9.b>, Iterable<Integer>> f(int migrationStart) {
            TreeMap<Integer, y9.b> treeMap = this.migrations.get(Integer.valueOf(migrationStart));
            if (treeMap == null) {
                return null;
            }
            return l30.z.a(treeMap, treeMap.keySet());
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lu9/t$f;", "", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class f {
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class g extends kotlin.jvm.internal.p implements z30.a<j0> {
        g(Object obj) {
            super(0, obj, t.class, "onClosed", "onClosed()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((t) this.receiver).M();
        }
    }

    private final void H() {
        f();
        ga.c cVarL1 = v().l1();
        if (!cVarL1.y1()) {
            u().B();
        }
        if (cVarL1.D1()) {
            cVarL1.Y();
        } else {
            cVarL1.B();
        }
    }

    private final void I() {
        v().l1().j0();
        if (F()) {
            return;
        }
        u().v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        o0 o0Var = this.coroutineScope;
        p pVar = null;
        if (o0Var == null) {
            kotlin.jvm.internal.s.y("coroutineScope");
            o0Var = null;
        }
        p0.e(o0Var, null, 1, null);
        u().z();
        p pVar2 = this.connectionManager;
        if (pVar2 == null) {
            kotlin.jvm.internal.s.y("connectionManager");
        } else {
            pVar = pVar2;
        }
        pVar.F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(t tVar, ga.c it) {
        kotlin.jvm.internal.s.i(it, "it");
        tVar.H();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ga.d k(t tVar, c config) {
        kotlin.jvm.internal.s.i(config, "config");
        return tVar.o(config);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(t tVar, ga.c it) {
        kotlin.jvm.internal.s.i(it, "it");
        tVar.I();
        return j0.f45804a;
    }

    public final Map<g40.d<?>, List<g40.d<?>>> A() {
        return z();
    }

    protected Map<Class<?>, List<Class<?>>> B() {
        return r0.i();
    }

    public final p30.h C() {
        p30.h hVar = this.transactionContext;
        if (hVar != null) {
            return hVar;
        }
        kotlin.jvm.internal.s.y("transactionContext");
        return null;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getUseTempTrackingTable() {
        return this.useTempTrackingTable;
    }

    public final boolean E() {
        p pVar = this.connectionManager;
        if (pVar == null) {
            kotlin.jvm.internal.s.y("connectionManager");
            pVar = null;
        }
        return pVar.G() != null;
    }

    public boolean F() {
        return L() && v().l1().y1();
    }

    public void G(c configuration) {
        p30.h coroutineContext;
        kotlin.jvm.internal.s.i(configuration, "configuration");
        this.useTempTrackingTable = configuration.getUseTempTrackingTable();
        this.connectionManager = l(configuration);
        this.internalTracker = m();
        u.a(this, configuration);
        u.c(this, configuration);
        p30.h hVar = configuration.queryCoroutineContext;
        o0 o0Var = null;
        if (hVar != null) {
            h.b bVar = hVar.get(p30.e.INSTANCE);
            kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            k0 k0Var = (k0) bVar;
            Executor executorA = t1.a(k0Var);
            this.internalQueryExecutor = executorA;
            if (executorA == null) {
                kotlin.jvm.internal.s.y("internalQueryExecutor");
                executorA = null;
            }
            this.internalTransactionExecutor = new b0(executorA);
            this.coroutineScope = p0.a(configuration.queryCoroutineContext.plus(w2.a((b2) configuration.queryCoroutineContext.get(b2.INSTANCE))));
            if (E()) {
                o0 o0Var2 = this.coroutineScope;
                if (o0Var2 == null) {
                    kotlin.jvm.internal.s.y("coroutineScope");
                    o0Var2 = null;
                }
                coroutineContext = o0Var2.getCoroutineContext().plus(k0Var.U1(1));
            } else {
                o0 o0Var3 = this.coroutineScope;
                if (o0Var3 == null) {
                    kotlin.jvm.internal.s.y("coroutineScope");
                    o0Var3 = null;
                }
                coroutineContext = o0Var3.getCoroutineContext();
            }
            this.transactionContext = coroutineContext;
        } else {
            this.internalQueryExecutor = configuration.queryExecutor;
            this.internalTransactionExecutor = new b0(configuration.transactionExecutor);
            Executor executor = this.internalQueryExecutor;
            if (executor == null) {
                kotlin.jvm.internal.s.y("internalQueryExecutor");
                executor = null;
            }
            o0 o0VarA = p0.a(t1.b(executor).plus(w2.b(null, 1, null)));
            this.coroutineScope = o0VarA;
            if (o0VarA == null) {
                kotlin.jvm.internal.s.y("coroutineScope");
                o0VarA = null;
            }
            p30.h coroutineContext2 = o0VarA.getCoroutineContext();
            Executor executor2 = this.internalTransactionExecutor;
            if (executor2 == null) {
                kotlin.jvm.internal.s.y("internalTransactionExecutor");
                executor2 = null;
            }
            this.transactionContext = coroutineContext2.plus(t1.b(executor2));
        }
        this.allowMainThreadQueries = configuration.allowMainThreadQueries;
        p pVar = this.connectionManager;
        if (pVar == null) {
            kotlin.jvm.internal.s.y("connectionManager");
            pVar = null;
        }
        ga.d dVarG = pVar.G();
        if (dVarG != null) {
            while (!(dVarG instanceof z9.l)) {
                if (!(dVarG instanceof u9.d)) {
                    dVarG = null;
                    break;
                }
                dVarG = ((u9.d) dVarG).getDelegate();
            }
        } else {
            dVarG = null;
            break;
        }
        z9.l lVar = (z9.l) dVarG;
        if (lVar != null) {
            lVar.g(configuration);
        }
        p pVar2 = this.connectionManager;
        if (pVar2 == null) {
            kotlin.jvm.internal.s.y("connectionManager");
            pVar2 = null;
        }
        ga.d dVarG2 = pVar2.G();
        if (dVarG2 != null) {
            while (!(dVarG2 instanceof z9.g)) {
                if (!(dVarG2 instanceof u9.d)) {
                    dVarG2 = null;
                    break;
                }
                dVarG2 = ((u9.d) dVarG2).getDelegate();
            }
        } else {
            dVarG2 = null;
            break;
        }
        z9.g gVar = (z9.g) dVarG2;
        if (gVar != null) {
            this.autoCloser = gVar.getAutoCloser();
            z9.b bVarE = gVar.getAutoCloser();
            o0 o0Var4 = this.coroutineScope;
            if (o0Var4 == null) {
                kotlin.jvm.internal.s.y("coroutineScope");
            } else {
                o0Var = o0Var4;
            }
            bVarE.k(o0Var);
            u().y(gVar.getAutoCloser());
        }
        if (configuration.multiInstanceInvalidationServiceIntent != null) {
            if (configuration.name == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            u().n(configuration.context, configuration.name, configuration.multiInstanceInvalidationServiceIntent);
        }
    }

    protected final void J(fa.b connection) {
        kotlin.jvm.internal.s.i(connection, "connection");
        u().o(connection);
    }

    public final boolean K() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public final boolean L() {
        p pVar = this.connectionManager;
        if (pVar == null) {
            kotlin.jvm.internal.s.y("connectionManager");
            pVar = null;
        }
        return pVar.J();
    }

    public <V> V N(Callable<V> body) {
        kotlin.jvm.internal.s.i(body, "body");
        h();
        try {
            V vCall = body.call();
            P();
            return vCall;
        } finally {
            p();
        }
    }

    public void O(Runnable body) {
        kotlin.jvm.internal.s.i(body, "body");
        h();
        try {
            body.run();
            P();
        } finally {
            p();
        }
    }

    @l30.e
    public void P() {
        v().l1().V();
    }

    public final <R> Object Q(boolean z11, z30.p<? super d0, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        p pVar2 = this.connectionManager;
        if (pVar2 == null) {
            kotlin.jvm.internal.s.y("connectionManager");
            pVar2 = null;
        }
        return pVar2.K(z11, pVar, continuation);
    }

    public final void e(g40.d<?> kclass, Object converter) {
        kotlin.jvm.internal.s.i(kclass, "kclass");
        kotlin.jvm.internal.s.i(converter, "converter");
        this.typeConverters.put(kclass, converter);
    }

    public void f() {
        if (!this.allowMainThreadQueries && K()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void g() {
        if (E() && !F() && this.suspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @l30.e
    public void h() {
        f();
        z9.b bVar = this.autoCloser;
        if (bVar == null) {
            H();
        } else {
            bVar.h(new z30.l() { // from class: u9.r
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return t.i(this.f75534a, (ga.c) obj);
                }
            });
        }
    }

    public List<y9.b> j(Map<g40.d<? extends y9.a>, ? extends y9.a> autoMigrationSpecs) {
        kotlin.jvm.internal.s.i(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(r0.e(autoMigrationSpecs.size()));
        Iterator<T> it = autoMigrationSpecs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(y30.a.b((g40.d) entry.getKey()), entry.getValue());
        }
        return r(linkedHashMap);
    }

    public final p l(c configuration) {
        x xVar;
        kotlin.jvm.internal.s.i(configuration, "configuration");
        try {
            y yVarN = n();
            kotlin.jvm.internal.s.g(yVarN, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            xVar = (x) yVarN;
        } catch (l30.r unused) {
            xVar = null;
        }
        return xVar == null ? new p(configuration, (z30.l<? super c, ? extends ga.d>) new z30.l() { // from class: u9.s
            @Override // z30.l
            public final Object invoke(Object obj) {
                return t.k(this.f75535a, (c) obj);
            }
        }) : new p(configuration, xVar);
    }

    protected abstract androidx.room.c m();

    protected y n() {
        throw new l30.r(null, 1, null);
    }

    @l30.e
    protected ga.d o(c config) {
        kotlin.jvm.internal.s.i(config, "config");
        throw new l30.r(null, 1, null);
    }

    @l30.e
    public void p() {
        z9.b bVar = this.autoCloser;
        if (bVar == null) {
            I();
        } else {
            bVar.h(new z30.l() { // from class: u9.q
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return t.q(this.f75533a, (ga.c) obj);
                }
            });
        }
    }

    @l30.e
    public List<y9.b> r(Map<Class<? extends y9.a>, y9.a> autoMigrationSpecs) {
        kotlin.jvm.internal.s.i(autoMigrationSpecs, "autoMigrationSpecs");
        return kotlin.collections.u.n();
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final v9.a getCloseBarrier() {
        return this.closeBarrier;
    }

    public final o0 t() {
        o0 o0Var = this.coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        kotlin.jvm.internal.s.y("coroutineScope");
        return null;
    }

    public androidx.room.c u() {
        androidx.room.c cVar = this.internalTracker;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.s.y("internalTracker");
        return null;
    }

    public ga.d v() {
        p pVar = this.connectionManager;
        if (pVar == null) {
            kotlin.jvm.internal.s.y("connectionManager");
            pVar = null;
        }
        ga.d dVarG = pVar.G();
        if (dVarG != null) {
            return dVarG;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    public final p30.h w() {
        o0 o0Var = this.coroutineScope;
        if (o0Var == null) {
            kotlin.jvm.internal.s.y("coroutineScope");
            o0Var = null;
        }
        return o0Var.getCoroutineContext();
    }

    public Set<g40.d<? extends y9.a>> x() {
        Set<Class<? extends y9.a>> setY = y();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(setY, 10));
        Iterator<T> it = setY.iterator();
        while (it.hasNext()) {
            arrayList.add(y30.a.e((Class) it.next()));
        }
        return kotlin.collections.u.p1(arrayList);
    }

    @l30.e
    public Set<Class<? extends y9.a>> y() {
        return a1.d();
    }

    protected Map<g40.d<?>, List<g40.d<?>>> z() {
        Set<Map.Entry<Class<?>, List<Class<?>>>> setEntrySet = B().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(r0.e(kotlin.collections.u.y(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            g40.d dVarE = y30.a.e(cls);
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(y30.a.e((Class) it2.next()));
            }
            l30.s sVarA = l30.z.a(dVarE, arrayList);
            linkedHashMap.put(sVarA.c(), sVarA.d());
        }
        return linkedHashMap;
    }
}
