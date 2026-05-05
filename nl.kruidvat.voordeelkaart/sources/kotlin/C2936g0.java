package kotlin;

import com.adyen.threeds2.R;
import com.google.protobuf.s1;
import cx.x;
import j$.time.temporal.ChronoUnit;
import java.util.List;
import kotlin.C2940i0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pv.r;
import pv.w;
import z30.l;

/* JADX INFO: renamed from: sv.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Timestamp.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\t\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\b\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u0016\"P\u0010$\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001aj\u0002`\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"P\u0010'\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001aj\u0002`\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#\"P\u0010)\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001aj\u0002`\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b(\u0010#\"P\u0010+\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001aj\u0002`\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b*\u0010#\"P\u0010-\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001aj\u0002`\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b,\u0010#\"P\u0010/\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001aj\u0002`\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b.\u0010#\"P\u00101\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001aj\u0002`\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b0\u0010#\"P\u00103\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001aj\u0002`\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010!\u001a\u0004\b2\u0010#\"P\u00105\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001aj\u0002`\u001e0\u001aj\u0002`\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010!\u001a\u0004\b4\u0010#¨\u00066"}, d2 = {"Lcom/google/protobuf/s1;", "t", "", "seconds", "nanos", "s", "(Lcom/google/protobuf/s1;JJ)Lcom/google/protobuf/s1;", "r", "(Lcom/google/protobuf/s1;J)Lcom/google/protobuf/s1;", "q", "p", "", "unit", "j$/time/temporal/ChronoUnit", "c", "(Ljava/lang/String;)Lj$/time/temporal/ChronoUnit;", "", "", "o", "(JI)Z", "microseconds", "l", "(J)Z", "milliseconds", "m", "n", "Lkotlin/Function1;", "", "Lpv/r;", "Lsv/n;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateDocument;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateFunction;", "a", "Lz30/l;", "d", "()Lz30/l;", "evaluateTimestampAdd", "b", "e", "evaluateTimestampSub", "getEvaluateTimestampTrunc", "evaluateTimestampTrunc", "f", "evaluateTimestampToUnixMicros", "g", "evaluateTimestampToUnixMillis", "h", "evaluateTimestampToUnixSeconds", "i", "evaluateUnixMicrosToTimestamp", "j", "evaluateUnixMillisToTimestamp", "k", "evaluateUnixSecondsToTimestamp", "com.google.firebase-firebase-firestore"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2936g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69817a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69818b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69819c = C2940i0.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f69825i;

    /* JADX INFO: renamed from: sv.g0$a */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.g0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1064a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69826a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f69827b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l f69828c;

            /* JADX INFO: renamed from: sv.g0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Utils.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1065a implements z30.a<AbstractC2949n> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ l f69829a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ r f69830b;

                public C1065a(l lVar, r rVar) {
                    this.f69829a = lVar;
                    this.f69830b = rVar;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final AbstractC2949n invoke() {
                    return (AbstractC2949n) this.f69829a.invoke(this.f69830b);
                }
            }

            /* JADX INFO: renamed from: sv.g0$a$a$b */
            /* JADX INFO: compiled from: Utils.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class b implements z30.a<AbstractC2949n> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ l f69831a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ r f69832b;

                public b(l lVar, r rVar) {
                    this.f69831a = lVar;
                    this.f69832b = rVar;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final AbstractC2949n invoke() {
                    return (AbstractC2949n) this.f69831a.invoke(this.f69832b);
                }
            }

            /* JADX INFO: renamed from: sv.g0$a$a$c */
            /* JADX INFO: compiled from: Utils.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class c implements z30.a<AbstractC2949n> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ l f69833a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ r f69834b;

                public c(l lVar, r rVar) {
                    this.f69833a = lVar;
                    this.f69834b = rVar;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final AbstractC2949n invoke() {
                    return (AbstractC2949n) this.f69833a.invoke(this.f69834b);
                }
            }

            public C1064a(l lVar, l lVar2, l lVar3) {
                this.f69826a = lVar;
                this.f69827b = lVar2;
                this.f69828c = lVar3;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:95:0x01ab A[Catch: Exception -> 0x01bf, TryCatch #0 {Exception -> 0x01bf, blocks: (B:3:0x000b, B:5:0x0026, B:7:0x0029, B:9:0x003f, B:11:0x0042, B:13:0x0058, B:15:0x005b, B:17:0x0068, B:28:0x0083, B:30:0x0086, B:33:0x008e, B:40:0x00a3, B:42:0x00ae, B:51:0x00c7, B:53:0x00ca, B:57:0x00d8, B:59:0x00e2, B:61:0x0105, B:63:0x0108, B:65:0x0117, B:66:0x011b, B:90:0x0190, B:68:0x0120, B:71:0x012a, B:93:0x019d, B:95:0x01ab, B:97:0x01ae, B:72:0x0139, B:75:0x0142, B:76:0x014d, B:79:0x0156, B:80:0x0162, B:83:0x016b, B:84:0x017a, B:87:0x0183, B:88:0x0188, B:92:0x0193, B:99:0x01b5, B:46:0x00b8, B:101:0x01bc, B:37:0x0098, B:22:0x0073), top: B:105:0x000b }] */
            /* JADX WARN: Removed duplicated region for block: B:97:0x01ae A[Catch: Exception -> 0x01bf, TryCatch #0 {Exception -> 0x01bf, blocks: (B:3:0x000b, B:5:0x0026, B:7:0x0029, B:9:0x003f, B:11:0x0042, B:13:0x0058, B:15:0x005b, B:17:0x0068, B:28:0x0083, B:30:0x0086, B:33:0x008e, B:40:0x00a3, B:42:0x00ae, B:51:0x00c7, B:53:0x00ca, B:57:0x00d8, B:59:0x00e2, B:61:0x0105, B:63:0x0108, B:65:0x0117, B:66:0x011b, B:90:0x0190, B:68:0x0120, B:71:0x012a, B:93:0x019d, B:95:0x01ab, B:97:0x01ae, B:72:0x0139, B:75:0x0142, B:76:0x014d, B:79:0x0156, B:80:0x0162, B:83:0x016b, B:84:0x017a, B:87:0x0183, B:88:0x0188, B:92:0x0193, B:99:0x01b5, B:46:0x00b8, B:101:0x01bc, B:37:0x0098, B:22:0x0073), top: B:105:0x000b }] */
            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.AbstractC2949n invoke(pv.r r8) {
                /*
                    Method dump skipped, instruction units count: 476
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2936g0.a.C1064a.invoke(pv.r):sv.n");
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 3) {
                return new C1064a(params.get(0), params.get(1), params.get(2));
            }
            throw vv.b.a("Function should have exactly 3 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.g0$b */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: sv.g0$b$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69835a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f69836b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l f69837c;

            /* JADX INFO: renamed from: sv.g0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Utils.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1066a implements z30.a<AbstractC2949n> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ l f69838a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ r f69839b;

                public C1066a(l lVar, r rVar) {
                    this.f69838a = lVar;
                    this.f69839b = rVar;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final AbstractC2949n invoke() {
                    return (AbstractC2949n) this.f69838a.invoke(this.f69839b);
                }
            }

            /* JADX INFO: renamed from: sv.g0$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Utils.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1067b implements z30.a<AbstractC2949n> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ l f69840a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ r f69841b;

                public C1067b(l lVar, r rVar) {
                    this.f69840a = lVar;
                    this.f69841b = rVar;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final AbstractC2949n invoke() {
                    return (AbstractC2949n) this.f69840a.invoke(this.f69841b);
                }
            }

            /* JADX INFO: renamed from: sv.g0$b$a$c */
            /* JADX INFO: compiled from: Utils.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class c implements z30.a<AbstractC2949n> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ l f69842a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ r f69843b;

                public c(l lVar, r rVar) {
                    this.f69842a = lVar;
                    this.f69843b = rVar;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final AbstractC2949n invoke() {
                    return (AbstractC2949n) this.f69842a.invoke(this.f69843b);
                }
            }

            public a(l lVar, l lVar2, l lVar3) {
                this.f69835a = lVar;
                this.f69836b = lVar2;
                this.f69837c = lVar3;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:95:0x01ab A[Catch: Exception -> 0x01bf, TryCatch #0 {Exception -> 0x01bf, blocks: (B:3:0x000b, B:5:0x0026, B:7:0x0029, B:9:0x003f, B:11:0x0042, B:13:0x0058, B:15:0x005b, B:17:0x0068, B:28:0x0083, B:30:0x0086, B:33:0x008e, B:40:0x00a3, B:42:0x00ae, B:51:0x00c7, B:53:0x00ca, B:57:0x00d8, B:59:0x00e2, B:61:0x0105, B:63:0x0108, B:65:0x0117, B:66:0x011b, B:90:0x0190, B:68:0x0120, B:71:0x012a, B:93:0x019d, B:95:0x01ab, B:97:0x01ae, B:72:0x0139, B:75:0x0142, B:76:0x014d, B:79:0x0156, B:80:0x0162, B:83:0x016b, B:84:0x017a, B:87:0x0183, B:88:0x0188, B:92:0x0193, B:99:0x01b5, B:46:0x00b8, B:101:0x01bc, B:37:0x0098, B:22:0x0073), top: B:105:0x000b }] */
            /* JADX WARN: Removed duplicated region for block: B:97:0x01ae A[Catch: Exception -> 0x01bf, TryCatch #0 {Exception -> 0x01bf, blocks: (B:3:0x000b, B:5:0x0026, B:7:0x0029, B:9:0x003f, B:11:0x0042, B:13:0x0058, B:15:0x005b, B:17:0x0068, B:28:0x0083, B:30:0x0086, B:33:0x008e, B:40:0x00a3, B:42:0x00ae, B:51:0x00c7, B:53:0x00ca, B:57:0x00d8, B:59:0x00e2, B:61:0x0105, B:63:0x0108, B:65:0x0117, B:66:0x011b, B:90:0x0190, B:68:0x0120, B:71:0x012a, B:93:0x019d, B:95:0x01ab, B:97:0x01ae, B:72:0x0139, B:75:0x0142, B:76:0x014d, B:79:0x0156, B:80:0x0162, B:83:0x016b, B:84:0x017a, B:87:0x0183, B:88:0x0188, B:92:0x0193, B:99:0x01b5, B:46:0x00b8, B:101:0x01bc, B:37:0x0098, B:22:0x0073), top: B:105:0x000b }] */
            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.AbstractC2949n invoke(pv.r r8) {
                /*
                    Method dump skipped, instruction units count: 476
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2936g0.b.a.invoke(pv.r):sv.n");
            }
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 3) {
                return new a(params.get(0), params.get(1), params.get(2));
            }
            throw vv.b.a("Function should have exactly 3 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.g0$c */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69844a;

        /* JADX INFO: renamed from: sv.g0$c$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69845a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69846b;

            public a(l lVar, x.c cVar) {
                this.f69845a = lVar;
                this.f69846b = cVar;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                try {
                    AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69845a.invoke(input);
                    if (abstractC2949n.getIsError()) {
                        return C2951o.f69932g;
                    }
                    x value = abstractC2949n.getValue();
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 != -1 && i11 != 1) {
                        if (cVarA0 != this.f69846b) {
                            return C2951o.f69932g;
                        }
                        try {
                            long jV0 = value.v0();
                            return !C2936g0.l(jV0) ? C2951o.f69932g : AbstractC2949n.INSTANCE.m(Math.floorDiv(jV0, 1000000L), C2938h0.a(jV0, 1000000) * 1000);
                        } catch (Exception unused) {
                            return C2951o.f69932g;
                        }
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public c(x.c cVar) {
            this.f69844a = cVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69844a);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.g0$d */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69847a;

        /* JADX INFO: renamed from: sv.g0$d$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69848a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69849b;

            public a(l lVar, x.c cVar) {
                this.f69848a = lVar;
                this.f69849b = cVar;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                try {
                    AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69848a.invoke(input);
                    if (abstractC2949n.getIsError()) {
                        return C2951o.f69932g;
                    }
                    x value = abstractC2949n.getValue();
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 != -1 && i11 != 1) {
                        if (cVarA0 != this.f69849b) {
                            return C2951o.f69932g;
                        }
                        try {
                            long jV0 = value.v0();
                            return !C2936g0.m(jV0) ? C2951o.f69932g : AbstractC2949n.INSTANCE.m(Math.floorDiv(jV0, 1000L), C2938h0.a(jV0, 1000) * 1000000);
                        } catch (Exception unused) {
                            return C2951o.f69932g;
                        }
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public d(x.c cVar) {
            this.f69847a = cVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69847a);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.g0$e */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69850a;

        /* JADX INFO: renamed from: sv.g0$e$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69851a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69852b;

            public a(l lVar, x.c cVar) {
                this.f69851a = lVar;
                this.f69852b = cVar;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                try {
                    AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69851a.invoke(input);
                    if (abstractC2949n.getIsError()) {
                        return C2951o.f69932g;
                    }
                    x value = abstractC2949n.getValue();
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 != -1 && i11 != 1) {
                        if (cVarA0 != this.f69852b) {
                            return C2951o.f69932g;
                        }
                        try {
                            long jV0 = value.v0();
                            return !C2936g0.n(jV0) ? C2951o.f69932g : AbstractC2949n.INSTANCE.m(jV0, 0);
                        } catch (Exception unused) {
                            return C2951o.f69932g;
                        }
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public e(x.c cVar) {
            this.f69850a = cVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69850a);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.g0$f */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69853a;

        /* JADX INFO: renamed from: sv.g0$f$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69854a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69855b;

            public a(l lVar, x.c cVar) {
                this.f69854a = lVar;
                this.f69855b = cVar;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                try {
                    AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69854a.invoke(input);
                    if (abstractC2949n.getIsError()) {
                        return C2951o.f69932g;
                    }
                    x value = abstractC2949n.getValue();
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 != -1 && i11 != 1) {
                        if (cVarA0 != this.f69855b) {
                            return C2951o.f69932g;
                        }
                        try {
                            s1 s1VarZ0 = value.z0();
                            if (C2936g0.o(s1VarZ0.e0(), s1VarZ0.d0())) {
                                return AbstractC2949n.INSTANCE.k(s1VarZ0.e0() < -9223372036854L ? ft.d.a(ft.d.b(s1VarZ0.e0() + 1, 1000000L), (((long) s1VarZ0.d0()) / 1000) - 1000000) : ft.d.a(ft.d.b(s1VarZ0.e0(), 1000000L), ((long) s1VarZ0.d0()) / 1000));
                            }
                            return C2951o.f69932g;
                        } catch (Exception unused) {
                            return C2951o.f69932g;
                        }
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public f(x.c cVar) {
            this.f69853a = cVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69853a);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.g0$g */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69856a;

        /* JADX INFO: renamed from: sv.g0$g$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69857a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69858b;

            public a(l lVar, x.c cVar) {
                this.f69857a = lVar;
                this.f69858b = cVar;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                s.i(input, "input");
                try {
                    AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69857a.invoke(input);
                    if (abstractC2949n.getIsError()) {
                        return C2951o.f69932g;
                    }
                    x value = abstractC2949n.getValue();
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 != -1 && i11 != 1) {
                        if (cVarA0 != this.f69858b) {
                            return C2951o.f69932g;
                        }
                        try {
                            s1 s1VarZ0 = value.z0();
                            if (C2936g0.o(s1VarZ0.e0(), s1VarZ0.d0())) {
                                return AbstractC2949n.INSTANCE.k((s1VarZ0.e0() >= 0 || s1VarZ0.d0() <= 0) ? ft.d.a(ft.d.b(s1VarZ0.e0(), 1000L), ((long) s1VarZ0.d0()) / 1000000) : ft.d.a(ft.d.b(s1VarZ0.e0() + 1, 1000L), (((long) s1VarZ0.d0()) / 1000000) - 1000));
                            }
                            return C2951o.f69932g;
                        } catch (Exception unused) {
                            return C2951o.f69932g;
                        }
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public g(x.c cVar) {
            this.f69856a = cVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69856a);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    /* JADX INFO: renamed from: sv.g0$h */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<? super r, ? extends AbstractC2949n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x.c f69859a;

        /* JADX INFO: renamed from: sv.g0$h$a */
        /* JADX INFO: compiled from: Utils.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements l<r, AbstractC2949n> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f69860a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.c f69861b;

            public a(l lVar, x.c cVar) {
                this.f69860a = lVar;
                this.f69861b = cVar;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2949n invoke(r input) {
                AbstractC2949n abstractC2949nK;
                s.i(input, "input");
                try {
                    AbstractC2949n abstractC2949n = (AbstractC2949n) this.f69860a.invoke(input);
                    if (abstractC2949n.getIsError()) {
                        return C2951o.f69932g;
                    }
                    x value = abstractC2949n.getValue();
                    x.c cVarA0 = value != null ? value.A0() : null;
                    int i11 = cVarA0 == null ? -1 : C2940i0.a.f69911a[cVarA0.ordinal()];
                    if (i11 != -1 && i11 != 1) {
                        if (cVarA0 != this.f69861b) {
                            return C2951o.f69932g;
                        }
                        try {
                            s1 s1VarZ0 = value.z0();
                            if (C2936g0.o(s1VarZ0.e0(), s1VarZ0.d0())) {
                                long jD0 = s1VarZ0.d0();
                                abstractC2949nK = (0 > jD0 || jD0 >= 1000000000) ? C2951o.f69932g : AbstractC2949n.INSTANCE.k(s1VarZ0.e0());
                            } else {
                                abstractC2949nK = C2951o.f69932g;
                            }
                            return abstractC2949nK;
                        } catch (Exception unused) {
                            return C2951o.f69932g;
                        }
                    }
                    return AbstractC2949n.INSTANCE.g();
                } catch (Exception unused2) {
                    return C2951o.f69932g;
                }
            }
        }

        public h(x.c cVar) {
            this.f69859a = cVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l<r, AbstractC2949n> invoke(List<? extends l<? super r, ? extends AbstractC2949n>> params) {
            s.i(params, "params");
            if (params.size() == 1) {
                return new a(params.get(0), this.f69859a);
            }
            throw vv.b.a("Function should have exactly 1 params, but %d were given.", Integer.valueOf(params.size()));
        }
    }

    static {
        x.c cVar = x.c.TIMESTAMP_VALUE;
        f69820d = new f(cVar);
        f69821e = new g(cVar);
        f69822f = new h(cVar);
        x.c cVar2 = x.c.INTEGER_VALUE;
        f69823g = new c(cVar2);
        f69824h = new d(cVar2);
        f69825i = new e(cVar2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final ChronoUnit c(String unit) {
        s.i(unit, "unit");
        switch (unit.hashCode()) {
            case -1074026988:
                if (unit.equals("minute")) {
                    return ChronoUnit.MINUTES;
                }
                break;
            case -906279820:
                if (unit.equals("second")) {
                    return ChronoUnit.SECONDS;
                }
                break;
            case -368353224:
                if (unit.equals("microsecond")) {
                    return ChronoUnit.MICROS;
                }
                break;
            case 99228:
                if (unit.equals("day")) {
                    return ChronoUnit.DAYS;
                }
                break;
            case 3208676:
                if (unit.equals("hour")) {
                    return ChronoUnit.HOURS;
                }
                break;
            case 1942410881:
                if (unit.equals("millisecond")) {
                    return ChronoUnit.MILLIS;
                }
                break;
        }
        throw new IllegalArgumentException("Unexpected timestamp unit: " + unit);
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> d() {
        return f69817a;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> e() {
        return f69818b;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> f() {
        return f69820d;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> g() {
        return f69821e;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> h() {
        return f69822f;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> i() {
        return f69823g;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> j() {
        return f69824h;
    }

    public static final l<List<? extends l<? super r, ? extends AbstractC2949n>>, l<r, AbstractC2949n>> k() {
        return f69825i;
    }

    public static final boolean l(long j11) {
        return j11 >= -62135596800000000L && j11 <= 253402300799999999L;
    }

    public static final boolean m(long j11) {
        return j11 >= -62135596800000L && j11 <= 253402300799999L;
    }

    public static final boolean n(long j11) {
        return j11 >= -62135596800L && j11 <= 253402300799L;
    }

    public static final boolean o(long j11, int i11) {
        return j11 >= -62135596800L && j11 <= 253402300799L && i11 >= 0 && ((long) i11) < 1000000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s1 p(s1 s1Var, long j11) {
        return j11 == 0 ? s1Var : w.b0(ft.d.c(s1Var.e0(), j11), s1Var.d0());
    }

    public static final s1 q(s1 t11, long j11, long j12) {
        s.i(t11, "t");
        if (j12 == 0) {
            return p(t11, j11);
        }
        long jD0 = ((long) t11.d0()) - j12;
        return w.b0(ft.d.c(t11.e0(), ft.d.c(j11, jD0 / 1000000000)), (int) (jD0 % ((long) 1000000000)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s1 r(s1 s1Var, long j11) {
        return j11 == 0 ? s1Var : w.b0(ft.d.a(s1Var.e0(), j11), s1Var.d0());
    }

    public static final s1 s(s1 t11, long j11, long j12) {
        s.i(t11, "t");
        if (j12 == 0) {
            return r(t11, j11);
        }
        long jD0 = ((long) t11.d0()) + j12;
        return w.b0(ft.d.a(ft.d.a(t11.e0(), j11), jD0 / 1000000000), (int) (jD0 % ((long) 1000000000)));
    }
}
