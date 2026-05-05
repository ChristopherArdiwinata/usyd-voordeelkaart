package za;

import ab.NetworkRequestCompat;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import com.adyen.threeds2.R;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import ra.d;
import ra.o0;

/* JADX INFO: compiled from: WorkTypeConverters.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020!2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0007¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010$\u001a\u00020!H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020!H\u0001¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020!2\u0006\u0010*\u001a\u00020'H\u0001¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lza/w1;", "", "<init>", "()V", "Lra/o0$c;", "state", "", "k", "(Lra/o0$c;)I", "value", "g", "(I)Lra/o0$c;", "Lra/a;", "backoffPolicy", "a", "(Lra/a;)I", "d", "(I)Lra/a;", "Lra/x;", "networkType", "h", "(Lra/x;)I", "e", "(I)Lra/x;", "Lra/f0;", "policy", "i", "(Lra/f0;)I", "f", "(I)Lra/f0;", "", "Lra/d$c;", "triggers", "", "j", "(Ljava/util/Set;)[B", "bytes", "b", "([B)Ljava/util/Set;", "Lab/p;", "l", "([B)Lab/p;", "requestCompat", "c", "(Lab/p;)[B", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w1 f92272a = new w1();

    /* JADX INFO: compiled from: WorkTypeConverters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f92273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f92274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f92275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f92276d;

        static {
            int[] iArr = new int[o0.c.values().length];
            try {
                iArr[o0.c.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o0.c.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o0.c.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o0.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[o0.c.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[o0.c.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f92273a = iArr;
            int[] iArr2 = new int[ra.a.values().length];
            try {
                iArr2[ra.a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ra.a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f92274b = iArr2;
            int[] iArr3 = new int[ra.x.values().length];
            try {
                iArr3[ra.x.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[ra.x.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[ra.x.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[ra.x.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[ra.x.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f92275c = iArr3;
            int[] iArr4 = new int[ra.f0.values().length];
            try {
                iArr4[ra.f0.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[ra.f0.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            f92276d = iArr4;
        }
    }

    private w1() {
    }

    public static final int a(ra.a backoffPolicy) {
        kotlin.jvm.internal.s.i(backoffPolicy, "backoffPolicy");
        int i11 = a.f92274b[backoffPolicy.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Set<d.c> b(byte[] bytes) {
        ObjectInputStream objectInputStream;
        kotlin.jvm.internal.s.i(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
            } finally {
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        try {
            int i11 = objectInputStream.readInt();
            for (int i12 = 0; i12 < i11; i12++) {
                Uri uri = Uri.parse(objectInputStream.readUTF());
                boolean z11 = objectInputStream.readBoolean();
                kotlin.jvm.internal.s.f(uri);
                linkedHashSet.add(new d.c(uri, z11));
            }
            l30.j0 j0Var = l30.j0.f45804a;
            v30.b.a(objectInputStream, null);
            l30.j0 j0Var2 = l30.j0.f45804a;
            v30.b.a(byteArrayInputStream, null);
            return linkedHashSet;
        } finally {
        }
    }

    public static final byte[] c(NetworkRequestCompat requestCompat) {
        kotlin.jvm.internal.s.i(requestCompat, "requestCompat");
        if (Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        NetworkRequest networkRequestB = requestCompat.b();
        if (networkRequestB == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] iArrC = ab.q.c(networkRequestB);
                int[] iArrB = ab.q.b(networkRequestB);
                objectOutputStream.writeInt(iArrC.length);
                for (int i11 : iArrC) {
                    objectOutputStream.writeInt(i11);
                }
                objectOutputStream.writeInt(iArrB.length);
                for (int i12 : iArrB) {
                    objectOutputStream.writeInt(i12);
                }
                l30.j0 j0Var = l30.j0.f45804a;
                v30.b.a(objectOutputStream, null);
                v30.b.a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.s.h(byteArray, "toByteArray(...)");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static final ra.a d(int value) {
        if (value == 0) {
            return ra.a.EXPONENTIAL;
        }
        if (value == 1) {
            return ra.a.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to BackoffPolicy");
    }

    public static final ra.x e(int value) {
        if (value == 0) {
            return ra.x.NOT_REQUIRED;
        }
        if (value == 1) {
            return ra.x.CONNECTED;
        }
        if (value == 2) {
            return ra.x.UNMETERED;
        }
        if (value == 3) {
            return ra.x.NOT_ROAMING;
        }
        if (value == 4) {
            return ra.x.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && value == 5) {
            return ra.x.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to NetworkType");
    }

    public static final ra.f0 f(int value) {
        if (value == 0) {
            return ra.f0.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (value == 1) {
            return ra.f0.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to OutOfQuotaPolicy");
    }

    public static final o0.c g(int value) {
        if (value == 0) {
            return o0.c.ENQUEUED;
        }
        if (value == 1) {
            return o0.c.RUNNING;
        }
        if (value == 2) {
            return o0.c.SUCCEEDED;
        }
        if (value == 3) {
            return o0.c.FAILED;
        }
        if (value == 4) {
            return o0.c.BLOCKED;
        }
        if (value == 5) {
            return o0.c.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to State");
    }

    public static final int h(ra.x networkType) {
        kotlin.jvm.internal.s.i(networkType, "networkType");
        int i11 = a.f92275c[networkType.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 3) {
            return 2;
        }
        if (i11 == 4) {
            return 3;
        }
        if (i11 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && networkType == ra.x.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
    }

    public static final int i(ra.f0 policy) {
        kotlin.jvm.internal.s.i(policy, "policy");
        int i11 = a.f92276d[policy.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final byte[] j(Set<d.c> triggers) {
        kotlin.jvm.internal.s.i(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                for (d.c cVar : triggers) {
                    objectOutputStream.writeUTF(cVar.getUri().toString());
                    objectOutputStream.writeBoolean(cVar.getIsTriggeredForDescendants());
                }
                l30.j0 j0Var = l30.j0.f45804a;
                v30.b.a(objectOutputStream, null);
                v30.b.a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.s.h(byteArray, "toByteArray(...)");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static final int k(o0.c state) {
        kotlin.jvm.internal.s.i(state, "state");
        switch (a.f92273a[state.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final NetworkRequestCompat l(byte[] bytes) {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        if (Build.VERSION.SDK_INT < 28 || bytes.length == 0) {
            return new NetworkRequestCompat(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i11 = objectInputStream.readInt();
                int[] iArr = new int[i11];
                for (int i12 = 0; i12 < i11; i12++) {
                    iArr[i12] = objectInputStream.readInt();
                }
                int i13 = objectInputStream.readInt();
                int[] iArr2 = new int[i13];
                for (int i14 = 0; i14 < i13; i14++) {
                    iArr2[i14] = objectInputStream.readInt();
                }
                NetworkRequestCompat networkRequestCompatB = ab.n.f1348a.b(iArr2, iArr);
                v30.b.a(objectInputStream, null);
                v30.b.a(byteArrayInputStream, null);
                return networkRequestCompatB;
            } finally {
            }
        } finally {
        }
    }
}
