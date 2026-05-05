package com.google.android.gms.measurement.internal;

import android.app.BroadcastOptions;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.me;
import com.google.android.gms.internal.measurement.pf;
import com.google.android.gms.internal.measurement.zzmr;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class pd implements b8 {
    private static volatile pd K;
    private long A;
    private final Map B;
    private final Map C;
    private final Map D;
    private da F;
    private String G;
    private x H;
    private long I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o6 f16511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u5 f16512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f16513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private x5 f16514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private uc f16515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f16516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final td f16517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ba f16518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private xb f16519i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final cd f16520j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g6 f16521k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final w6 f16522l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f16524n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f16525o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f16526p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f16528r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f16529s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f16530t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f16531u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f16532v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private FileLock f16533w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private FileChannel f16534x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f16535y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f16536z;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f16523m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Deque f16527q = new LinkedList();
    private final Map E = new HashMap();
    private final xd J = new kd(this);

    pd(qd qdVar, w6 w6Var) {
        kq.q.l(qdVar);
        this.f16522l = w6.O(qdVar.f16575a, null, null);
        this.A = -1L;
        this.f16520j = new cd(this);
        td tdVar = new td(this);
        tdVar.k();
        this.f16517g = tdVar;
        u5 u5Var = new u5(this);
        u5Var.k();
        this.f16512b = u5Var;
        o6 o6Var = new o6(this);
        o6Var.k();
        this.f16511a = o6Var;
        this.B = new HashMap();
        this.C = new HashMap();
        this.D = new HashMap();
        b().t(new dd(this, qdVar));
    }

    public static pd F(Context context) {
        kq.q.l(context);
        kq.q.l(context.getApplicationContext());
        if (K == null) {
            synchronized (pd.class) {
                try {
                    if (K == null) {
                        K = new pd((qd) kq.q.l(new qd(context)), null);
                    }
                } finally {
                }
            }
        }
        return K;
    }

    static final void G(com.google.android.gms.internal.measurement.m6 m6Var, int i11, String str) {
        List listV = m6Var.v();
        for (int i12 = 0; i12 < listV.size(); i12++) {
            if ("_err".equals(((com.google.android.gms.internal.measurement.r6) listV.get(i12)).F())) {
                return;
            }
        }
        com.google.android.gms.internal.measurement.q6 q6VarQ = com.google.android.gms.internal.measurement.r6.Q();
        q6VarQ.w("_err");
        q6VarQ.B(i11);
        com.google.android.gms.internal.measurement.r6 r6Var = (com.google.android.gms.internal.measurement.r6) q6VarQ.s();
        com.google.android.gms.internal.measurement.q6 q6VarQ2 = com.google.android.gms.internal.measurement.r6.Q();
        q6VarQ2.w("_ev");
        q6VarQ2.y(str);
        com.google.android.gms.internal.measurement.r6 r6Var2 = (com.google.android.gms.internal.measurement.r6) q6VarQ2.s();
        m6Var.B(r6Var);
        m6Var.B(r6Var2);
    }

    static final void H(com.google.android.gms.internal.measurement.m6 m6Var, @NonNull String str) {
        List listV = m6Var.v();
        for (int i11 = 0; i11 < listV.size(); i11++) {
            if (str.equals(((com.google.android.gms.internal.measurement.r6) listV.get(i11)).F())) {
                m6Var.F(i11);
                return;
            }
        }
    }

    private final int I(String str, o oVar) {
        mr.r rVar;
        mr.q qVarM;
        o6 o6Var = this.f16511a;
        if (o6Var.R(str) == null) {
            oVar.c(mr.r.AD_PERSONALIZATION, n.FAILSAFE);
            return 1;
        }
        v5 v5VarJ0 = F0().J0(str);
        if (v5VarJ0 != null && c3.c(v5VarJ0.I()).a() == mr.q.POLICY && (qVarM = o6Var.m(str, (rVar = mr.r.AD_PERSONALIZATION))) != mr.q.UNINITIALIZED) {
            oVar.c(rVar, n.REMOTE_ENFORCED_DEFAULT);
            return qVarM == mr.q.GRANTED ? 0 : 1;
        }
        mr.r rVar2 = mr.r.AD_PERSONALIZATION;
        oVar.c(rVar2, n.REMOTE_DEFAULT);
        return o6Var.P(str, rVar2) ? 0 : 1;
    }

    private final Map J(com.google.android.gms.internal.measurement.n6 n6Var) {
        HashMap map = new HashMap();
        K0();
        for (Map.Entry entry : td.t(n6Var, "gad_").entrySet()) {
            map.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return map;
    }

    private final x K() {
        if (this.H == null) {
            this.H = new gd(this, this.f16522l);
        }
        return this.H;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final void v0() {
        b().h();
        if (this.f16527q.isEmpty() || K().c()) {
            return;
        }
        long jMax = Math.max(0L, ((long) ((Integer) c5.C0.b(null)).intValue()) - (e().c() - this.I));
        a().w().b("Scheduling notify next app runnable, delay in ms", Long.valueOf(jMax));
        K().b(jMax);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(40:8|(5:9|10|(4:12|13|(4:15|(1:22)|25|488)(18:26|27|(2:35|(3:37|(1:44)(1:43)|45)(0))(1:34)|46|(2:48|(3:50|(4:53|(1:493)(2:59|490)|60|51)|489))|61|62|(5:64|65|(3:68|(0)|(7:117|(5:121|(2:123|504)(2:124|(2:126|503)(1:505))|127|118|119)|502|128|(2:131|(3:137|(1:139)(2:140|(3:142|(3:145|(1:147)(1:521)|143)|520))|148)(2:135|136))(1:130)|149|(2:151|(6:(2:156|(6:158|159|193|(9:195|(4:198|(2:211|(2:213|507)(1:509))(5:202|(5:205|(2:208|206)|511|209|203)|510|210|508)|214|196)|506|215|(4:218|(3:513|220|516)(1:515)|514|216)|512|221|(2:224|222)|517)(1:225)|226|487))|160|193|(0)(0)|226|487)(7:161|162|192|193|(0)(0)|226|487))(2:163|(8:165|(6:(2:170|(6:172|159|193|(0)(0)|226|487))|173|193|(0)(0)|226|487)|162|192|193|(0)(0)|226|487)(7:174|(2:185|(2:186|(2:188|(2:519|190)(1:191))(1:518)))(0)|192|193|(0)(0)|226|487)))(3:136|149|(0)(0)))|71|(0)(0))(1:72)|70|(3:73|74|(3:76|(2:78|496)(2:79|(2:81|495)(1:497))|82)(1:494))|83|(1:87)(1:86)|(1:89)|90|(1:92)(1:93)|94|(2:97|(4:99|(4:102|(2:104|500)(2:105|(2:107|499)(1:501))|108|100)|498|(1:(1:114)(1:115))(1:(1:111)(2:112|(0)(0)))))|(0)(0))|227)(1:486)|475|476)|228|(3:230|(2:232|(2:234|524)(2:235|(1:525)(3:237|(1:239)(1:240)|(1:527)(2:244|523))))(0)|245)|522|246|(3:247|248|(1:528)(2:250|(2:529|252)(1:530)))|253|(1:255)(2:256|(1:258))|259|(1:261)(1:262)|263|(1:265)(1:266)|267|(6:270|(1:272)|273|(2:275|532)(1:533)|276|268)|531|277|(2:282|(1:286))(1:281)|287|(1:289)|290|(1:292)|293|(1:301)|302|(10:484|304|(7:307|308|(5:310|(1:314)|(1:331)(5:318|(1:322)|324|(1:329)(1:328)|330)|332|333)(7:335|336|(6:477|338|339|344|(6:346|(3:349|(3:542|351|(3:353|359|(1:361)(7:362|(6:364|(1:366)|369|(1:371)(1:373)|372|(4:375|(1:383)|384|540)(4:385|(3:387|(1:389)|390)(5:391|(1:393)(1:394)|395|(3:397|(1:399)|400)(2:402|(1:404))|401)|405|538))(1:368)|367|369|(0)(0)|372|(0)(0)))(2:354|(0)(0)))(1:357)|347)|541|358|359|(0)(0))(3:358|359|(0)(0))|406)(1:343)|342|344|(0)(0)|406)|334|539|406|305)|537|407|(1:409)|410|(2:413|411)|543|414)(1:415)|416|(1:418)(13:420|(9:422|(1:424)(1:425)|426|(1:428)(1:429)|430|(1:432)(1:433)|434|(1:436)(1:437)|438)|439|(4:441|442|(2:450|(1:452)(1:453))(1:447)|454)(1:455)|456|(3:(2:460|535)(1:536)|461|457)|534|462|(1:464)|465|480|466|470)|419|439|(0)(0)|456|(1:457)|534|462|(0)|465|480|466|470) */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x0dda, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x0ddb, code lost:
    
        r3.f16952a.a().o().c("Failed to remove unused event metadata. appId", com.google.android.gms.measurement.internal.p5.x(r1), r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03bd A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:3:0x0017, B:5:0x002e, B:8:0x0038, B:9:0x004e, B:12:0x0060, B:15:0x008a, B:17:0x00bf, B:20:0x00d0, B:22:0x00da, B:227:0x06d0, B:26:0x0107, B:29:0x0119, B:31:0x011f, B:46:0x0163, B:48:0x0171, B:51:0x0191, B:53:0x0197, B:55:0x01a7, B:57:0x01b5, B:59:0x01c5, B:60:0x01d2, B:61:0x01d5, B:64:0x01eb, B:73:0x021e, B:76:0x0228, B:78:0x0236, B:82:0x027d, B:79:0x0253, B:81:0x0263, B:86:0x028a, B:89:0x02bf, B:90:0x02e9, B:92:0x0322, B:94:0x0328, B:97:0x0334, B:99:0x036b, B:100:0x0386, B:102:0x038c, B:104:0x039a, B:108:0x03af, B:105:0x03a3, B:111:0x03b6, B:114:0x03bd, B:115:0x03d5, B:117:0x03ee, B:118:0x03fa, B:121:0x0404, B:127:0x0427, B:124:0x0416, B:149:0x04a5, B:151:0x04b1, B:154:0x04c2, B:156:0x04d3, B:158:0x04df, B:193:0x05ab, B:195:0x05b1, B:196:0x05bd, B:198:0x05c3, B:200:0x05d3, B:202:0x05dd, B:203:0x05ee, B:205:0x05f4, B:206:0x060f, B:208:0x0615, B:209:0x0633, B:210:0x0640, B:214:0x0665, B:211:0x0646, B:213:0x0652, B:215:0x066c, B:216:0x0682, B:218:0x0688, B:220:0x069b, B:221:0x06a8, B:222:0x06ac, B:224:0x06b2, B:226:0x06be, B:163:0x04fc, B:165:0x050a, B:168:0x051d, B:170:0x052f, B:172:0x053b, B:174:0x054b, B:176:0x055a, B:179:0x0566, B:181:0x0570, B:183:0x057a, B:186:0x0585, B:188:0x058b, B:190:0x059b, B:191:0x05a6, B:131:0x042f, B:133:0x043b, B:135:0x0447, B:148:0x048d, B:140:0x0465, B:143:0x0477, B:145:0x047d, B:147:0x0487, B:35:0x012b, B:37:0x0138, B:39:0x0144, B:41:0x014a, B:45:0x0155, B:230:0x06ea, B:232:0x06f8, B:234:0x0701, B:245:0x0731, B:235:0x0709, B:237:0x0712, B:239:0x0718, B:242:0x0724, B:244:0x072c, B:246:0x0734, B:247:0x0740, B:250:0x0748, B:252:0x075a, B:253:0x0765, B:255:0x076d, B:259:0x0793, B:261:0x07ad, B:263:0x07c2, B:265:0x07dc, B:267:0x07f1, B:268:0x07ff, B:270:0x0805, B:272:0x0815, B:273:0x081c, B:275:0x0828, B:276:0x082f, B:277:0x0832, B:279:0x0874, B:281:0x087a, B:287:0x08a1, B:289:0x08a9, B:290:0x08b2, B:292:0x08b8, B:293:0x08be, B:295:0x08d3, B:297:0x08e3, B:299:0x08f3, B:301:0x08fb, B:302:0x08fe, B:310:0x0974, B:312:0x098d, B:314:0x09a3, B:316:0x09a8, B:318:0x09ac, B:320:0x09b0, B:322:0x09ba, B:324:0x09c3, B:326:0x09c7, B:328:0x09cd, B:330:0x09d8, B:332:0x09e6, B:338:0x0a0e, B:341:0x0a16, B:282:0x0888, B:284:0x088e, B:286:0x0894, B:266:0x07ee, B:262:0x07bf, B:256:0x0773, B:258:0x0779), top: B:482:0x0017, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03d5 A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:3:0x0017, B:5:0x002e, B:8:0x0038, B:9:0x004e, B:12:0x0060, B:15:0x008a, B:17:0x00bf, B:20:0x00d0, B:22:0x00da, B:227:0x06d0, B:26:0x0107, B:29:0x0119, B:31:0x011f, B:46:0x0163, B:48:0x0171, B:51:0x0191, B:53:0x0197, B:55:0x01a7, B:57:0x01b5, B:59:0x01c5, B:60:0x01d2, B:61:0x01d5, B:64:0x01eb, B:73:0x021e, B:76:0x0228, B:78:0x0236, B:82:0x027d, B:79:0x0253, B:81:0x0263, B:86:0x028a, B:89:0x02bf, B:90:0x02e9, B:92:0x0322, B:94:0x0328, B:97:0x0334, B:99:0x036b, B:100:0x0386, B:102:0x038c, B:104:0x039a, B:108:0x03af, B:105:0x03a3, B:111:0x03b6, B:114:0x03bd, B:115:0x03d5, B:117:0x03ee, B:118:0x03fa, B:121:0x0404, B:127:0x0427, B:124:0x0416, B:149:0x04a5, B:151:0x04b1, B:154:0x04c2, B:156:0x04d3, B:158:0x04df, B:193:0x05ab, B:195:0x05b1, B:196:0x05bd, B:198:0x05c3, B:200:0x05d3, B:202:0x05dd, B:203:0x05ee, B:205:0x05f4, B:206:0x060f, B:208:0x0615, B:209:0x0633, B:210:0x0640, B:214:0x0665, B:211:0x0646, B:213:0x0652, B:215:0x066c, B:216:0x0682, B:218:0x0688, B:220:0x069b, B:221:0x06a8, B:222:0x06ac, B:224:0x06b2, B:226:0x06be, B:163:0x04fc, B:165:0x050a, B:168:0x051d, B:170:0x052f, B:172:0x053b, B:174:0x054b, B:176:0x055a, B:179:0x0566, B:181:0x0570, B:183:0x057a, B:186:0x0585, B:188:0x058b, B:190:0x059b, B:191:0x05a6, B:131:0x042f, B:133:0x043b, B:135:0x0447, B:148:0x048d, B:140:0x0465, B:143:0x0477, B:145:0x047d, B:147:0x0487, B:35:0x012b, B:37:0x0138, B:39:0x0144, B:41:0x014a, B:45:0x0155, B:230:0x06ea, B:232:0x06f8, B:234:0x0701, B:245:0x0731, B:235:0x0709, B:237:0x0712, B:239:0x0718, B:242:0x0724, B:244:0x072c, B:246:0x0734, B:247:0x0740, B:250:0x0748, B:252:0x075a, B:253:0x0765, B:255:0x076d, B:259:0x0793, B:261:0x07ad, B:263:0x07c2, B:265:0x07dc, B:267:0x07f1, B:268:0x07ff, B:270:0x0805, B:272:0x0815, B:273:0x081c, B:275:0x0828, B:276:0x082f, B:277:0x0832, B:279:0x0874, B:281:0x087a, B:287:0x08a1, B:289:0x08a9, B:290:0x08b2, B:292:0x08b8, B:293:0x08be, B:295:0x08d3, B:297:0x08e3, B:299:0x08f3, B:301:0x08fb, B:302:0x08fe, B:310:0x0974, B:312:0x098d, B:314:0x09a3, B:316:0x09a8, B:318:0x09ac, B:320:0x09b0, B:322:0x09ba, B:324:0x09c3, B:326:0x09c7, B:328:0x09cd, B:330:0x09d8, B:332:0x09e6, B:338:0x0a0e, B:341:0x0a16, B:282:0x0888, B:284:0x088e, B:286:0x0894, B:266:0x07ee, B:262:0x07bf, B:256:0x0773, B:258:0x0779), top: B:482:0x0017, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03ee A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:3:0x0017, B:5:0x002e, B:8:0x0038, B:9:0x004e, B:12:0x0060, B:15:0x008a, B:17:0x00bf, B:20:0x00d0, B:22:0x00da, B:227:0x06d0, B:26:0x0107, B:29:0x0119, B:31:0x011f, B:46:0x0163, B:48:0x0171, B:51:0x0191, B:53:0x0197, B:55:0x01a7, B:57:0x01b5, B:59:0x01c5, B:60:0x01d2, B:61:0x01d5, B:64:0x01eb, B:73:0x021e, B:76:0x0228, B:78:0x0236, B:82:0x027d, B:79:0x0253, B:81:0x0263, B:86:0x028a, B:89:0x02bf, B:90:0x02e9, B:92:0x0322, B:94:0x0328, B:97:0x0334, B:99:0x036b, B:100:0x0386, B:102:0x038c, B:104:0x039a, B:108:0x03af, B:105:0x03a3, B:111:0x03b6, B:114:0x03bd, B:115:0x03d5, B:117:0x03ee, B:118:0x03fa, B:121:0x0404, B:127:0x0427, B:124:0x0416, B:149:0x04a5, B:151:0x04b1, B:154:0x04c2, B:156:0x04d3, B:158:0x04df, B:193:0x05ab, B:195:0x05b1, B:196:0x05bd, B:198:0x05c3, B:200:0x05d3, B:202:0x05dd, B:203:0x05ee, B:205:0x05f4, B:206:0x060f, B:208:0x0615, B:209:0x0633, B:210:0x0640, B:214:0x0665, B:211:0x0646, B:213:0x0652, B:215:0x066c, B:216:0x0682, B:218:0x0688, B:220:0x069b, B:221:0x06a8, B:222:0x06ac, B:224:0x06b2, B:226:0x06be, B:163:0x04fc, B:165:0x050a, B:168:0x051d, B:170:0x052f, B:172:0x053b, B:174:0x054b, B:176:0x055a, B:179:0x0566, B:181:0x0570, B:183:0x057a, B:186:0x0585, B:188:0x058b, B:190:0x059b, B:191:0x05a6, B:131:0x042f, B:133:0x043b, B:135:0x0447, B:148:0x048d, B:140:0x0465, B:143:0x0477, B:145:0x047d, B:147:0x0487, B:35:0x012b, B:37:0x0138, B:39:0x0144, B:41:0x014a, B:45:0x0155, B:230:0x06ea, B:232:0x06f8, B:234:0x0701, B:245:0x0731, B:235:0x0709, B:237:0x0712, B:239:0x0718, B:242:0x0724, B:244:0x072c, B:246:0x0734, B:247:0x0740, B:250:0x0748, B:252:0x075a, B:253:0x0765, B:255:0x076d, B:259:0x0793, B:261:0x07ad, B:263:0x07c2, B:265:0x07dc, B:267:0x07f1, B:268:0x07ff, B:270:0x0805, B:272:0x0815, B:273:0x081c, B:275:0x0828, B:276:0x082f, B:277:0x0832, B:279:0x0874, B:281:0x087a, B:287:0x08a1, B:289:0x08a9, B:290:0x08b2, B:292:0x08b8, B:293:0x08be, B:295:0x08d3, B:297:0x08e3, B:299:0x08f3, B:301:0x08fb, B:302:0x08fe, B:310:0x0974, B:312:0x098d, B:314:0x09a3, B:316:0x09a8, B:318:0x09ac, B:320:0x09b0, B:322:0x09ba, B:324:0x09c3, B:326:0x09c7, B:328:0x09cd, B:330:0x09d8, B:332:0x09e6, B:338:0x0a0e, B:341:0x0a16, B:282:0x0888, B:284:0x088e, B:286:0x0894, B:266:0x07ee, B:262:0x07bf, B:256:0x0773, B:258:0x0779), top: B:482:0x0017, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04b1 A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:3:0x0017, B:5:0x002e, B:8:0x0038, B:9:0x004e, B:12:0x0060, B:15:0x008a, B:17:0x00bf, B:20:0x00d0, B:22:0x00da, B:227:0x06d0, B:26:0x0107, B:29:0x0119, B:31:0x011f, B:46:0x0163, B:48:0x0171, B:51:0x0191, B:53:0x0197, B:55:0x01a7, B:57:0x01b5, B:59:0x01c5, B:60:0x01d2, B:61:0x01d5, B:64:0x01eb, B:73:0x021e, B:76:0x0228, B:78:0x0236, B:82:0x027d, B:79:0x0253, B:81:0x0263, B:86:0x028a, B:89:0x02bf, B:90:0x02e9, B:92:0x0322, B:94:0x0328, B:97:0x0334, B:99:0x036b, B:100:0x0386, B:102:0x038c, B:104:0x039a, B:108:0x03af, B:105:0x03a3, B:111:0x03b6, B:114:0x03bd, B:115:0x03d5, B:117:0x03ee, B:118:0x03fa, B:121:0x0404, B:127:0x0427, B:124:0x0416, B:149:0x04a5, B:151:0x04b1, B:154:0x04c2, B:156:0x04d3, B:158:0x04df, B:193:0x05ab, B:195:0x05b1, B:196:0x05bd, B:198:0x05c3, B:200:0x05d3, B:202:0x05dd, B:203:0x05ee, B:205:0x05f4, B:206:0x060f, B:208:0x0615, B:209:0x0633, B:210:0x0640, B:214:0x0665, B:211:0x0646, B:213:0x0652, B:215:0x066c, B:216:0x0682, B:218:0x0688, B:220:0x069b, B:221:0x06a8, B:222:0x06ac, B:224:0x06b2, B:226:0x06be, B:163:0x04fc, B:165:0x050a, B:168:0x051d, B:170:0x052f, B:172:0x053b, B:174:0x054b, B:176:0x055a, B:179:0x0566, B:181:0x0570, B:183:0x057a, B:186:0x0585, B:188:0x058b, B:190:0x059b, B:191:0x05a6, B:131:0x042f, B:133:0x043b, B:135:0x0447, B:148:0x048d, B:140:0x0465, B:143:0x0477, B:145:0x047d, B:147:0x0487, B:35:0x012b, B:37:0x0138, B:39:0x0144, B:41:0x014a, B:45:0x0155, B:230:0x06ea, B:232:0x06f8, B:234:0x0701, B:245:0x0731, B:235:0x0709, B:237:0x0712, B:239:0x0718, B:242:0x0724, B:244:0x072c, B:246:0x0734, B:247:0x0740, B:250:0x0748, B:252:0x075a, B:253:0x0765, B:255:0x076d, B:259:0x0793, B:261:0x07ad, B:263:0x07c2, B:265:0x07dc, B:267:0x07f1, B:268:0x07ff, B:270:0x0805, B:272:0x0815, B:273:0x081c, B:275:0x0828, B:276:0x082f, B:277:0x0832, B:279:0x0874, B:281:0x087a, B:287:0x08a1, B:289:0x08a9, B:290:0x08b2, B:292:0x08b8, B:293:0x08be, B:295:0x08d3, B:297:0x08e3, B:299:0x08f3, B:301:0x08fb, B:302:0x08fe, B:310:0x0974, B:312:0x098d, B:314:0x09a3, B:316:0x09a8, B:318:0x09ac, B:320:0x09b0, B:322:0x09ba, B:324:0x09c3, B:326:0x09c7, B:328:0x09cd, B:330:0x09d8, B:332:0x09e6, B:338:0x0a0e, B:341:0x0a16, B:282:0x0888, B:284:0x088e, B:286:0x0894, B:266:0x07ee, B:262:0x07bf, B:256:0x0773, B:258:0x0779), top: B:482:0x0017, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04fc A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:3:0x0017, B:5:0x002e, B:8:0x0038, B:9:0x004e, B:12:0x0060, B:15:0x008a, B:17:0x00bf, B:20:0x00d0, B:22:0x00da, B:227:0x06d0, B:26:0x0107, B:29:0x0119, B:31:0x011f, B:46:0x0163, B:48:0x0171, B:51:0x0191, B:53:0x0197, B:55:0x01a7, B:57:0x01b5, B:59:0x01c5, B:60:0x01d2, B:61:0x01d5, B:64:0x01eb, B:73:0x021e, B:76:0x0228, B:78:0x0236, B:82:0x027d, B:79:0x0253, B:81:0x0263, B:86:0x028a, B:89:0x02bf, B:90:0x02e9, B:92:0x0322, B:94:0x0328, B:97:0x0334, B:99:0x036b, B:100:0x0386, B:102:0x038c, B:104:0x039a, B:108:0x03af, B:105:0x03a3, B:111:0x03b6, B:114:0x03bd, B:115:0x03d5, B:117:0x03ee, B:118:0x03fa, B:121:0x0404, B:127:0x0427, B:124:0x0416, B:149:0x04a5, B:151:0x04b1, B:154:0x04c2, B:156:0x04d3, B:158:0x04df, B:193:0x05ab, B:195:0x05b1, B:196:0x05bd, B:198:0x05c3, B:200:0x05d3, B:202:0x05dd, B:203:0x05ee, B:205:0x05f4, B:206:0x060f, B:208:0x0615, B:209:0x0633, B:210:0x0640, B:214:0x0665, B:211:0x0646, B:213:0x0652, B:215:0x066c, B:216:0x0682, B:218:0x0688, B:220:0x069b, B:221:0x06a8, B:222:0x06ac, B:224:0x06b2, B:226:0x06be, B:163:0x04fc, B:165:0x050a, B:168:0x051d, B:170:0x052f, B:172:0x053b, B:174:0x054b, B:176:0x055a, B:179:0x0566, B:181:0x0570, B:183:0x057a, B:186:0x0585, B:188:0x058b, B:190:0x059b, B:191:0x05a6, B:131:0x042f, B:133:0x043b, B:135:0x0447, B:148:0x048d, B:140:0x0465, B:143:0x0477, B:145:0x047d, B:147:0x0487, B:35:0x012b, B:37:0x0138, B:39:0x0144, B:41:0x014a, B:45:0x0155, B:230:0x06ea, B:232:0x06f8, B:234:0x0701, B:245:0x0731, B:235:0x0709, B:237:0x0712, B:239:0x0718, B:242:0x0724, B:244:0x072c, B:246:0x0734, B:247:0x0740, B:250:0x0748, B:252:0x075a, B:253:0x0765, B:255:0x076d, B:259:0x0793, B:261:0x07ad, B:263:0x07c2, B:265:0x07dc, B:267:0x07f1, B:268:0x07ff, B:270:0x0805, B:272:0x0815, B:273:0x081c, B:275:0x0828, B:276:0x082f, B:277:0x0832, B:279:0x0874, B:281:0x087a, B:287:0x08a1, B:289:0x08a9, B:290:0x08b2, B:292:0x08b8, B:293:0x08be, B:295:0x08d3, B:297:0x08e3, B:299:0x08f3, B:301:0x08fb, B:302:0x08fe, B:310:0x0974, B:312:0x098d, B:314:0x09a3, B:316:0x09a8, B:318:0x09ac, B:320:0x09b0, B:322:0x09ba, B:324:0x09c3, B:326:0x09c7, B:328:0x09cd, B:330:0x09d8, B:332:0x09e6, B:338:0x0a0e, B:341:0x0a16, B:282:0x0888, B:284:0x088e, B:286:0x0894, B:266:0x07ee, B:262:0x07bf, B:256:0x0773, B:258:0x0779), top: B:482:0x0017, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05b1 A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:3:0x0017, B:5:0x002e, B:8:0x0038, B:9:0x004e, B:12:0x0060, B:15:0x008a, B:17:0x00bf, B:20:0x00d0, B:22:0x00da, B:227:0x06d0, B:26:0x0107, B:29:0x0119, B:31:0x011f, B:46:0x0163, B:48:0x0171, B:51:0x0191, B:53:0x0197, B:55:0x01a7, B:57:0x01b5, B:59:0x01c5, B:60:0x01d2, B:61:0x01d5, B:64:0x01eb, B:73:0x021e, B:76:0x0228, B:78:0x0236, B:82:0x027d, B:79:0x0253, B:81:0x0263, B:86:0x028a, B:89:0x02bf, B:90:0x02e9, B:92:0x0322, B:94:0x0328, B:97:0x0334, B:99:0x036b, B:100:0x0386, B:102:0x038c, B:104:0x039a, B:108:0x03af, B:105:0x03a3, B:111:0x03b6, B:114:0x03bd, B:115:0x03d5, B:117:0x03ee, B:118:0x03fa, B:121:0x0404, B:127:0x0427, B:124:0x0416, B:149:0x04a5, B:151:0x04b1, B:154:0x04c2, B:156:0x04d3, B:158:0x04df, B:193:0x05ab, B:195:0x05b1, B:196:0x05bd, B:198:0x05c3, B:200:0x05d3, B:202:0x05dd, B:203:0x05ee, B:205:0x05f4, B:206:0x060f, B:208:0x0615, B:209:0x0633, B:210:0x0640, B:214:0x0665, B:211:0x0646, B:213:0x0652, B:215:0x066c, B:216:0x0682, B:218:0x0688, B:220:0x069b, B:221:0x06a8, B:222:0x06ac, B:224:0x06b2, B:226:0x06be, B:163:0x04fc, B:165:0x050a, B:168:0x051d, B:170:0x052f, B:172:0x053b, B:174:0x054b, B:176:0x055a, B:179:0x0566, B:181:0x0570, B:183:0x057a, B:186:0x0585, B:188:0x058b, B:190:0x059b, B:191:0x05a6, B:131:0x042f, B:133:0x043b, B:135:0x0447, B:148:0x048d, B:140:0x0465, B:143:0x0477, B:145:0x047d, B:147:0x0487, B:35:0x012b, B:37:0x0138, B:39:0x0144, B:41:0x014a, B:45:0x0155, B:230:0x06ea, B:232:0x06f8, B:234:0x0701, B:245:0x0731, B:235:0x0709, B:237:0x0712, B:239:0x0718, B:242:0x0724, B:244:0x072c, B:246:0x0734, B:247:0x0740, B:250:0x0748, B:252:0x075a, B:253:0x0765, B:255:0x076d, B:259:0x0793, B:261:0x07ad, B:263:0x07c2, B:265:0x07dc, B:267:0x07f1, B:268:0x07ff, B:270:0x0805, B:272:0x0815, B:273:0x081c, B:275:0x0828, B:276:0x082f, B:277:0x0832, B:279:0x0874, B:281:0x087a, B:287:0x08a1, B:289:0x08a9, B:290:0x08b2, B:292:0x08b8, B:293:0x08be, B:295:0x08d3, B:297:0x08e3, B:299:0x08f3, B:301:0x08fb, B:302:0x08fe, B:310:0x0974, B:312:0x098d, B:314:0x09a3, B:316:0x09a8, B:318:0x09ac, B:320:0x09b0, B:322:0x09ba, B:324:0x09c3, B:326:0x09c7, B:328:0x09cd, B:330:0x09d8, B:332:0x09e6, B:338:0x0a0e, B:341:0x0a16, B:282:0x0888, B:284:0x088e, B:286:0x0894, B:266:0x07ee, B:262:0x07bf, B:256:0x0773, B:258:0x0779), top: B:482:0x0017, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0709 A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:3:0x0017, B:5:0x002e, B:8:0x0038, B:9:0x004e, B:12:0x0060, B:15:0x008a, B:17:0x00bf, B:20:0x00d0, B:22:0x00da, B:227:0x06d0, B:26:0x0107, B:29:0x0119, B:31:0x011f, B:46:0x0163, B:48:0x0171, B:51:0x0191, B:53:0x0197, B:55:0x01a7, B:57:0x01b5, B:59:0x01c5, B:60:0x01d2, B:61:0x01d5, B:64:0x01eb, B:73:0x021e, B:76:0x0228, B:78:0x0236, B:82:0x027d, B:79:0x0253, B:81:0x0263, B:86:0x028a, B:89:0x02bf, B:90:0x02e9, B:92:0x0322, B:94:0x0328, B:97:0x0334, B:99:0x036b, B:100:0x0386, B:102:0x038c, B:104:0x039a, B:108:0x03af, B:105:0x03a3, B:111:0x03b6, B:114:0x03bd, B:115:0x03d5, B:117:0x03ee, B:118:0x03fa, B:121:0x0404, B:127:0x0427, B:124:0x0416, B:149:0x04a5, B:151:0x04b1, B:154:0x04c2, B:156:0x04d3, B:158:0x04df, B:193:0x05ab, B:195:0x05b1, B:196:0x05bd, B:198:0x05c3, B:200:0x05d3, B:202:0x05dd, B:203:0x05ee, B:205:0x05f4, B:206:0x060f, B:208:0x0615, B:209:0x0633, B:210:0x0640, B:214:0x0665, B:211:0x0646, B:213:0x0652, B:215:0x066c, B:216:0x0682, B:218:0x0688, B:220:0x069b, B:221:0x06a8, B:222:0x06ac, B:224:0x06b2, B:226:0x06be, B:163:0x04fc, B:165:0x050a, B:168:0x051d, B:170:0x052f, B:172:0x053b, B:174:0x054b, B:176:0x055a, B:179:0x0566, B:181:0x0570, B:183:0x057a, B:186:0x0585, B:188:0x058b, B:190:0x059b, B:191:0x05a6, B:131:0x042f, B:133:0x043b, B:135:0x0447, B:148:0x048d, B:140:0x0465, B:143:0x0477, B:145:0x047d, B:147:0x0487, B:35:0x012b, B:37:0x0138, B:39:0x0144, B:41:0x014a, B:45:0x0155, B:230:0x06ea, B:232:0x06f8, B:234:0x0701, B:245:0x0731, B:235:0x0709, B:237:0x0712, B:239:0x0718, B:242:0x0724, B:244:0x072c, B:246:0x0734, B:247:0x0740, B:250:0x0748, B:252:0x075a, B:253:0x0765, B:255:0x076d, B:259:0x0793, B:261:0x07ad, B:263:0x07c2, B:265:0x07dc, B:267:0x07f1, B:268:0x07ff, B:270:0x0805, B:272:0x0815, B:273:0x081c, B:275:0x0828, B:276:0x082f, B:277:0x0832, B:279:0x0874, B:281:0x087a, B:287:0x08a1, B:289:0x08a9, B:290:0x08b2, B:292:0x08b8, B:293:0x08be, B:295:0x08d3, B:297:0x08e3, B:299:0x08f3, B:301:0x08fb, B:302:0x08fe, B:310:0x0974, B:312:0x098d, B:314:0x09a3, B:316:0x09a8, B:318:0x09ac, B:320:0x09b0, B:322:0x09ba, B:324:0x09c3, B:326:0x09c7, B:328:0x09cd, B:330:0x09d8, B:332:0x09e6, B:338:0x0a0e, B:341:0x0a16, B:282:0x0888, B:284:0x088e, B:286:0x0894, B:266:0x07ee, B:262:0x07bf, B:256:0x0773, B:258:0x0779), top: B:482:0x0017, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0a4b A[Catch: all -> 0x0a7c, TryCatch #4 {all -> 0x0a7c, blocks: (B:304:0x0940, B:305:0x0953, B:307:0x0959, B:406:0x0c1c, B:336:0x09f8, B:344:0x0a31, B:346:0x0a4b, B:347:0x0a53, B:349:0x0a59, B:351:0x0a6b, B:359:0x0a86, B:361:0x0a9a, B:362:0x0abd, B:364:0x0ac9, B:366:0x0adf, B:369:0x0b24, B:375:0x0b40, B:377:0x0b4b, B:379:0x0b4f, B:381:0x0b53, B:383:0x0b57, B:384:0x0b63, B:385:0x0b6f, B:387:0x0b75, B:389:0x0b8b, B:390:0x0b90, B:405:0x0c19, B:391:0x0ba8, B:393:0x0bac, B:397:0x0bcf, B:399:0x0bef, B:400:0x0bf6, B:404:0x0c0c, B:394:0x0bb7, B:407:0x0c2a, B:409:0x0c39, B:410:0x0c3f, B:411:0x0c47, B:413:0x0c4d, B:416:0x0c67, B:418:0x0c77, B:439:0x0cf5, B:420:0x0c90, B:422:0x0c96, B:424:0x0c9e, B:426:0x0ca5, B:432:0x0cb3, B:434:0x0cba, B:436:0x0ce6, B:438:0x0ced, B:437:0x0cea, B:433:0x0cb7, B:425:0x0ca2), top: B:484:0x0940 }] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0a84 A[PHI: r10
      0x0a84: PHI (r10v7 java.lang.String) = (r10v6 java.lang.String), (r10v22 java.lang.String) binds: [B:345:0x0a49, B:541:0x0a84] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0a9a A[Catch: all -> 0x0a7c, TryCatch #4 {all -> 0x0a7c, blocks: (B:304:0x0940, B:305:0x0953, B:307:0x0959, B:406:0x0c1c, B:336:0x09f8, B:344:0x0a31, B:346:0x0a4b, B:347:0x0a53, B:349:0x0a59, B:351:0x0a6b, B:359:0x0a86, B:361:0x0a9a, B:362:0x0abd, B:364:0x0ac9, B:366:0x0adf, B:369:0x0b24, B:375:0x0b40, B:377:0x0b4b, B:379:0x0b4f, B:381:0x0b53, B:383:0x0b57, B:384:0x0b63, B:385:0x0b6f, B:387:0x0b75, B:389:0x0b8b, B:390:0x0b90, B:405:0x0c19, B:391:0x0ba8, B:393:0x0bac, B:397:0x0bcf, B:399:0x0bef, B:400:0x0bf6, B:404:0x0c0c, B:394:0x0bb7, B:407:0x0c2a, B:409:0x0c39, B:410:0x0c3f, B:411:0x0c47, B:413:0x0c4d, B:416:0x0c67, B:418:0x0c77, B:439:0x0cf5, B:420:0x0c90, B:422:0x0c96, B:424:0x0c9e, B:426:0x0ca5, B:432:0x0cb3, B:434:0x0cba, B:436:0x0ce6, B:438:0x0ced, B:437:0x0cea, B:433:0x0cb7, B:425:0x0ca2), top: B:484:0x0940 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0abd A[Catch: all -> 0x0a7c, TryCatch #4 {all -> 0x0a7c, blocks: (B:304:0x0940, B:305:0x0953, B:307:0x0959, B:406:0x0c1c, B:336:0x09f8, B:344:0x0a31, B:346:0x0a4b, B:347:0x0a53, B:349:0x0a59, B:351:0x0a6b, B:359:0x0a86, B:361:0x0a9a, B:362:0x0abd, B:364:0x0ac9, B:366:0x0adf, B:369:0x0b24, B:375:0x0b40, B:377:0x0b4b, B:379:0x0b4f, B:381:0x0b53, B:383:0x0b57, B:384:0x0b63, B:385:0x0b6f, B:387:0x0b75, B:389:0x0b8b, B:390:0x0b90, B:405:0x0c19, B:391:0x0ba8, B:393:0x0bac, B:397:0x0bcf, B:399:0x0bef, B:400:0x0bf6, B:404:0x0c0c, B:394:0x0bb7, B:407:0x0c2a, B:409:0x0c39, B:410:0x0c3f, B:411:0x0c47, B:413:0x0c4d, B:416:0x0c67, B:418:0x0c77, B:439:0x0cf5, B:420:0x0c90, B:422:0x0c96, B:424:0x0c9e, B:426:0x0ca5, B:432:0x0cb3, B:434:0x0cba, B:436:0x0ce6, B:438:0x0ced, B:437:0x0cea, B:433:0x0cb7, B:425:0x0ca2), top: B:484:0x0940 }] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0b3b  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0b40 A[Catch: all -> 0x0a7c, TryCatch #4 {all -> 0x0a7c, blocks: (B:304:0x0940, B:305:0x0953, B:307:0x0959, B:406:0x0c1c, B:336:0x09f8, B:344:0x0a31, B:346:0x0a4b, B:347:0x0a53, B:349:0x0a59, B:351:0x0a6b, B:359:0x0a86, B:361:0x0a9a, B:362:0x0abd, B:364:0x0ac9, B:366:0x0adf, B:369:0x0b24, B:375:0x0b40, B:377:0x0b4b, B:379:0x0b4f, B:381:0x0b53, B:383:0x0b57, B:384:0x0b63, B:385:0x0b6f, B:387:0x0b75, B:389:0x0b8b, B:390:0x0b90, B:405:0x0c19, B:391:0x0ba8, B:393:0x0bac, B:397:0x0bcf, B:399:0x0bef, B:400:0x0bf6, B:404:0x0c0c, B:394:0x0bb7, B:407:0x0c2a, B:409:0x0c39, B:410:0x0c3f, B:411:0x0c47, B:413:0x0c4d, B:416:0x0c67, B:418:0x0c77, B:439:0x0cf5, B:420:0x0c90, B:422:0x0c96, B:424:0x0c9e, B:426:0x0ca5, B:432:0x0cb3, B:434:0x0cba, B:436:0x0ce6, B:438:0x0ced, B:437:0x0cea, B:433:0x0cb7, B:425:0x0ca2), top: B:484:0x0940 }] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0b6f A[Catch: all -> 0x0a7c, TryCatch #4 {all -> 0x0a7c, blocks: (B:304:0x0940, B:305:0x0953, B:307:0x0959, B:406:0x0c1c, B:336:0x09f8, B:344:0x0a31, B:346:0x0a4b, B:347:0x0a53, B:349:0x0a59, B:351:0x0a6b, B:359:0x0a86, B:361:0x0a9a, B:362:0x0abd, B:364:0x0ac9, B:366:0x0adf, B:369:0x0b24, B:375:0x0b40, B:377:0x0b4b, B:379:0x0b4f, B:381:0x0b53, B:383:0x0b57, B:384:0x0b63, B:385:0x0b6f, B:387:0x0b75, B:389:0x0b8b, B:390:0x0b90, B:405:0x0c19, B:391:0x0ba8, B:393:0x0bac, B:397:0x0bcf, B:399:0x0bef, B:400:0x0bf6, B:404:0x0c0c, B:394:0x0bb7, B:407:0x0c2a, B:409:0x0c39, B:410:0x0c3f, B:411:0x0c47, B:413:0x0c4d, B:416:0x0c67, B:418:0x0c77, B:439:0x0cf5, B:420:0x0c90, B:422:0x0c96, B:424:0x0c9e, B:426:0x0ca5, B:432:0x0cb3, B:434:0x0cba, B:436:0x0ce6, B:438:0x0ced, B:437:0x0cea, B:433:0x0cb7, B:425:0x0ca2), top: B:484:0x0940 }] */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0cfb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0d5d  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0d7c  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0dad A[Catch: all -> 0x0d21, TryCatch #1 {all -> 0x0d21, blocks: (B:442:0x0cfd, B:444:0x0d12, B:447:0x0d19, B:454:0x0d4d, B:456:0x0d5f, B:457:0x0d76, B:460:0x0d7e, B:461:0x0d83, B:462:0x0d93, B:464:0x0dad, B:465:0x0dc8, B:466:0x0dd0, B:470:0x0dee, B:469:0x0ddb, B:450:0x0d24, B:452:0x0d30, B:453:0x0d36, B:471:0x0df7), top: B:479:0x002c, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r11v14, types: [com.google.android.gms.internal.measurement.m6, com.google.android.gms.internal.measurement.za] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [com.google.android.gms.internal.measurement.m6, com.google.android.gms.internal.measurement.za] */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [com.google.android.gms.internal.measurement.m6, com.google.android.gms.internal.measurement.za] */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.measurement.internal.pd] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.gms.measurement.internal.pd] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v17 */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r21v19 */
    /* JADX WARN: Type inference failed for: r21v20 */
    /* JADX WARN: Type inference failed for: r21v21 */
    /* JADX WARN: Type inference failed for: r21v22 */
    /* JADX WARN: Type inference failed for: r21v23 */
    /* JADX WARN: Type inference failed for: r28v10 */
    /* JADX WARN: Type inference failed for: r28v14 */
    /* JADX WARN: Type inference failed for: r28v15 */
    /* JADX WARN: Type inference failed for: r28v16 */
    /* JADX WARN: Type inference failed for: r28v17 */
    /* JADX WARN: Type inference failed for: r28v18 */
    /* JADX WARN: Type inference failed for: r28v19 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v20 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v115 */
    /* JADX WARN: Type inference failed for: r2v116 */
    /* JADX WARN: Type inference failed for: r2v117 */
    /* JADX WARN: Type inference failed for: r2v118 */
    /* JADX WARN: Type inference failed for: r2v119 */
    /* JADX WARN: Type inference failed for: r2v120 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.measurement.internal.pd] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33, types: [com.google.android.gms.measurement.internal.pd] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.google.android.gms.measurement.internal.pd] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.google.android.gms.measurement.internal.pd] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r9v10, types: [com.google.android.gms.internal.measurement.y6] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v17, types: [com.google.android.gms.internal.measurement.y6] */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v6, types: [com.google.android.gms.internal.measurement.y6, com.google.android.gms.internal.measurement.za] */
    /* JADX WARN: Type inference failed for: r9v7, types: [com.google.android.gms.internal.measurement.y6] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean M(java.lang.String r44, long r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.pd.M(java.lang.String, long):boolean");
    }

    private final void N(com.google.android.gms.internal.measurement.y6 y6Var, long j11, boolean z11) {
        Object obj;
        String str = true != z11 ? "_lte" : "_se";
        wd wdVarB0 = F0().B0(y6Var.G(), str);
        wd wdVar = (wdVarB0 == null || (obj = wdVarB0.f16858e) == null) ? new wd(y6Var.G(), "auto", str, e().a(), Long.valueOf(j11)) : new wd(y6Var.G(), "auto", str, e().a(), Long.valueOf(((Long) obj).longValue() + j11));
        com.google.android.gms.internal.measurement.p7 p7VarP = com.google.android.gms.internal.measurement.q7.P();
        p7VarP.w(str);
        p7VarP.v(e().a());
        Object obj2 = wdVar.f16858e;
        p7VarP.z(((Long) obj2).longValue());
        com.google.android.gms.internal.measurement.q7 q7Var = (com.google.android.gms.internal.measurement.q7) p7VarP.s();
        int iX = td.X(y6Var, str);
        if (iX >= 0) {
            y6Var.m1(iX, q7Var);
        } else {
            y6Var.n1(q7Var);
        }
        if (j11 > 0) {
            F0().A0(wdVar);
            a().w().c("Updated engagement user property. scope, value", true != z11 ? "lifetime" : "session-scoped", obj2);
        }
    }

    private final boolean O(com.google.android.gms.internal.measurement.m6 m6Var, com.google.android.gms.internal.measurement.m6 m6Var2) {
        kq.q.a("_e".equals(m6Var.G()));
        K0();
        com.google.android.gms.internal.measurement.r6 r6VarR = td.r((com.google.android.gms.internal.measurement.n6) m6Var.s(), "_sc");
        String strH = r6VarR == null ? null : r6VarR.H();
        K0();
        com.google.android.gms.internal.measurement.r6 r6VarR2 = td.r((com.google.android.gms.internal.measurement.n6) m6Var2.s(), "_pc");
        String strH2 = r6VarR2 != null ? r6VarR2.H() : null;
        if (strH2 == null || !strH2.equals(strH)) {
            return false;
        }
        kq.q.a("_e".equals(m6Var.G()));
        K0();
        com.google.android.gms.internal.measurement.r6 r6VarR3 = td.r((com.google.android.gms.internal.measurement.n6) m6Var.s(), "_et");
        if (r6VarR3 == null || !r6VarR3.I() || r6VarR3.J() <= 0) {
            return true;
        }
        long J = r6VarR3.J();
        K0();
        com.google.android.gms.internal.measurement.r6 r6VarR4 = td.r((com.google.android.gms.internal.measurement.n6) m6Var2.s(), "_et");
        if (r6VarR4 != null && r6VarR4.J() > 0) {
            J += r6VarR4.J();
        }
        K0();
        td.o(m6Var2, "_et", Long.valueOf(J));
        K0();
        td.o(m6Var, "_fr", 1L);
        return true;
    }

    private final boolean P() {
        b().h();
        O0();
        return F0().B() || !TextUtils.isEmpty(F0().r());
    }

    private static String Q(Map map, String str) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    private final void R() {
        long jMax;
        long jMax2;
        b().h();
        O0();
        if (this.f16525o > 0) {
            long jAbs = 3600000 - Math.abs(e().c() - this.f16525o);
            if (jAbs > 0) {
                a().w().b("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                G0().b();
                H0().n();
                return;
            }
            this.f16525o = 0L;
        }
        if (!this.f16522l.m() || !P()) {
            a().w().a("Nothing to upload or uploading impossible");
            G0().b();
            H0().n();
            return;
        }
        long jA = e().a();
        B0();
        long jMax3 = Math.max(0L, ((Long) c5.P.b(null)).longValue());
        boolean z11 = true;
        if (!F0().D() && !F0().s()) {
            z11 = false;
        }
        if (z11) {
            String strI = B0().i();
            if (TextUtils.isEmpty(strI) || ".none.".equals(strI)) {
                B0();
                jMax = Math.max(0L, ((Long) c5.J.b(null)).longValue());
            } else {
                B0();
                jMax = Math.max(0L, ((Long) c5.K.b(null)).longValue());
            }
        } else {
            B0();
            jMax = Math.max(0L, ((Long) c5.I.b(null)).longValue());
        }
        long jA2 = this.f16519i.f16888h.a();
        long jA3 = this.f16519i.f16889i.a();
        long j11 = 0;
        boolean z12 = z11;
        long jMax4 = Math.max(F0().y(), F0().A());
        if (jMax4 == 0) {
            jMax2 = 0;
        } else {
            long jAbs2 = jA - Math.abs(jMax4 - jA);
            long jAbs3 = jA - Math.abs(jA2 - jA);
            long jAbs4 = jA - Math.abs(jA3 - jA);
            jMax2 = jMax3 + jAbs2;
            long jMax5 = Math.max(jAbs3, jAbs4);
            if (z12 && jMax5 > 0) {
                jMax2 = Math.min(jAbs2, jMax5) + jMax;
            }
            if (!K0().S(jMax5, jMax)) {
                jMax2 = jMax5 + jMax;
            }
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i11 = 0;
                while (true) {
                    B0();
                    if (i11 >= Math.min(20, Math.max(0, ((Integer) c5.R.b(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    B0();
                    jMax2 += Math.max(j11, ((Long) c5.Q.b(null)).longValue()) * (1 << i11);
                    if (jMax2 > jAbs4) {
                        break;
                    }
                    i11++;
                    j11 = 0;
                }
            }
            j11 = 0;
        }
        if (jMax2 == j11) {
            a().w().a("Next upload time is 0");
            G0().b();
            H0().n();
            return;
        }
        if (!E0().m()) {
            a().w().a("No network");
            G0().a();
            H0().n();
            return;
        }
        long jA4 = this.f16519i.f16887g.a();
        B0();
        long jMax6 = Math.max(0L, ((Long) c5.G.b(null)).longValue());
        if (!K0().S(jA4, jMax6)) {
            jMax2 = Math.max(jMax2, jA4 + jMax6);
        }
        G0().b();
        long jA5 = jMax2 - e().a();
        if (jA5 <= 0) {
            B0();
            jA5 = Math.max(0L, ((Long) c5.L.b(null)).longValue());
            this.f16519i.f16888h.b(e().a());
        }
        a().w().b("Upload scheduled in approximately ms", Long.valueOf(jA5));
        H0().m(jA5);
    }

    private final void S() {
        b().h();
        if (this.f16530t || this.f16531u || this.f16532v) {
            a().w().d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f16530t), Boolean.valueOf(this.f16531u), Boolean.valueOf(this.f16532v));
            return;
        }
        a().w().a("Stopping uploading service(s)");
        List list = this.f16526p;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) kq.q.l(this.f16526p)).clear();
    }

    private final Boolean T(v5 v5Var) {
        try {
            if (v5Var.F0() != -2147483648L) {
                if (v5Var.F0() == rq.d.a(this.f16522l.d()).e(v5Var.o0(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = rq.d.a(this.f16522l.d()).e(v5Var.o0(), 0).versionName;
                String strD0 = v5Var.D0();
                if (strD0 != null && strD0.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final ae U(String str) {
        v5 v5VarJ0 = F0().J0(str);
        if (v5VarJ0 == null || TextUtils.isEmpty(v5VarJ0.D0())) {
            a().v().b("No app data available; dropping", str);
            return null;
        }
        Boolean boolT = T(v5VarJ0);
        if (boolT == null || boolT.booleanValue()) {
            return new ae(str, v5VarJ0.r0(), v5VarJ0.D0(), v5VarJ0.F0(), v5VarJ0.H0(), v5VarJ0.J0(), v5VarJ0.L0(), (String) null, v5VarJ0.d(), false, v5VarJ0.x0(), 0L, 0, v5VarJ0.P(), false, v5VarJ0.R(), v5VarJ0.b(), v5VarJ0.T(), g(str).l(), "", (String) null, v5VarJ0.V(), v5VarJ0.X(), g(str).b(), R0(str).e(), v5VarJ0.b0(), v5VarJ0.j0(), v5VarJ0.l0(), v5VarJ0.I(), 0L, v5VarJ0.M());
        }
        a().o().b("App version does not match; dropping. appId", p5.x(str));
        return null;
    }

    private final boolean V(String str, String str2) {
        c0 c0VarV0 = F0().v0(str, str2);
        return c0VarV0 == null || c0VarV0.f15962c < 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void W(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT < 34) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
        }
    }

    private static final boolean X(ae aeVar) {
        return !TextUtils.isEmpty(aeVar.f15894b);
    }

    private static final ad Y(ad adVar) {
        if (adVar == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (adVar.i()) {
            return adVar;
        }
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(adVar.getClass())));
    }

    private static final Boolean Z(ae aeVar) {
        Boolean bool = aeVar.f15908p;
        String str = aeVar.M;
        if (!TextUtils.isEmpty(str)) {
            mr.q qVarA = c3.c(str).a();
            mr.q qVar = mr.q.UNINITIALIZED;
            int iOrdinal = qVarA.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                return null;
            }
            if (iOrdinal == 2) {
                return Boolean.TRUE;
            }
            if (iOrdinal == 3) {
                return Boolean.FALSE;
            }
        }
        return bool;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071 A[Catch: all -> 0x0016, TryCatch #2 {all -> 0x0016, blocks: (B:4:0x0013, B:8:0x001b, B:16:0x0034, B:21:0x0080, B:20:0x0071, B:22:0x008c, B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7, B:88:0x0267), top: B:95:0x0013, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c A[Catch: all -> 0x0016, PHI: r0
      0x008c: PHI (r0v2 int) = (r0v0 int), (r0v37 int) binds: [B:9:0x0027, B:15:0x0032] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0016, blocks: (B:4:0x0013, B:8:0x001b, B:16:0x0034, B:21:0x0080, B:20:0x0071, B:22:0x008c, B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7, B:88:0x0267), top: B:95:0x0013, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c4 A[Catch: all -> 0x0016, SQLiteException -> 0x00b3, TryCatch #1 {SQLiteException -> 0x00b3, blocks: (B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7), top: B:94:0x00a3, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d7 A[Catch: all -> 0x0016, SQLiteException -> 0x00b3, TryCatch #1 {SQLiteException -> 0x00b3, blocks: (B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7), top: B:94:0x00a3, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fc A[Catch: all -> 0x0155, TryCatch #0 {all -> 0x0155, blocks: (B:32:0x00eb, B:33:0x00f4, B:35:0x00fc, B:37:0x0113, B:41:0x013d, B:43:0x0147, B:47:0x0158, B:48:0x015d, B:50:0x0163, B:52:0x017a, B:54:0x019f, B:56:0x01ba, B:58:0x01dd, B:59:0x01ee, B:60:0x01f2, B:62:0x01f8, B:63:0x01ff, B:66:0x020c, B:68:0x0210, B:71:0x0217, B:72:0x0218), top: B:93:0x00eb, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0163 A[Catch: all -> 0x0155, TryCatch #0 {all -> 0x0155, blocks: (B:32:0x00eb, B:33:0x00f4, B:35:0x00fc, B:37:0x0113, B:41:0x013d, B:43:0x0147, B:47:0x0158, B:48:0x015d, B:50:0x0163, B:52:0x017a, B:54:0x019f, B:56:0x01ba, B:58:0x01dd, B:59:0x01ee, B:60:0x01f2, B:62:0x01f8, B:63:0x01ff, B:66:0x020c, B:68:0x0210, B:71:0x0217, B:72:0x0218), top: B:93:0x00eb, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ba A[Catch: all -> 0x0155, TryCatch #0 {all -> 0x0155, blocks: (B:32:0x00eb, B:33:0x00f4, B:35:0x00fc, B:37:0x0113, B:41:0x013d, B:43:0x0147, B:47:0x0158, B:48:0x015d, B:50:0x0163, B:52:0x017a, B:54:0x019f, B:56:0x01ba, B:58:0x01dd, B:59:0x01ee, B:60:0x01f2, B:62:0x01f8, B:63:0x01ff, B:66:0x020c, B:68:0x0210, B:71:0x0217, B:72:0x0218), top: B:93:0x00eb, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f8 A[Catch: all -> 0x0155, TRY_LEAVE, TryCatch #0 {all -> 0x0155, blocks: (B:32:0x00eb, B:33:0x00f4, B:35:0x00fc, B:37:0x0113, B:41:0x013d, B:43:0x0147, B:47:0x0158, B:48:0x015d, B:50:0x0163, B:52:0x017a, B:54:0x019f, B:56:0x01ba, B:58:0x01dd, B:59:0x01ee, B:60:0x01f2, B:62:0x01f8, B:63:0x01ff, B:66:0x020c, B:68:0x0210, B:71:0x0217, B:72:0x0218), top: B:93:0x00eb, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0242 A[Catch: all -> 0x0016, SQLiteException -> 0x00b3, TryCatch #1 {SQLiteException -> 0x00b3, blocks: (B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7), top: B:94:0x00a3, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0256 A[Catch: all -> 0x0016, SQLiteException -> 0x00b3, TryCatch #1 {SQLiteException -> 0x00b3, blocks: (B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7), top: B:94:0x00a3, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void A(boolean r19, int r20, java.lang.Throwable r21, byte[] r22, java.lang.String r23, java.util.List r24) {
        /*
            Method dump skipped, instruction units count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.pd.A(boolean, int, java.lang.Throwable, byte[], java.lang.String, java.util.List):void");
    }

    protected final void A0() {
        b().h();
        F0().u();
        u uVarF0 = F0();
        uVarF0.h();
        uVarF0.j();
        if (uVarF0.a0()) {
            b5 b5Var = c5.f16032w0;
            if (((Long) b5Var.b(null)).longValue() != 0) {
                SQLiteDatabase sQLiteDatabaseU0 = uVarF0.u0();
                w6 w6Var = uVarF0.f16952a;
                int iDelete = sQLiteDatabaseU0.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(w6Var.e().a()), String.valueOf(b5Var.b(null))});
                if (iDelete > 0) {
                    w6Var.a().w().b("Deleted stale trigger uris. rowsDeleted", Integer.valueOf(iDelete));
                }
            }
        }
        if (this.f16519i.f16888h.a() == 0) {
            this.f16519i.f16888h.b(e().a());
        }
        R();
    }

    final void B(v5 v5Var) {
        b().h();
        if (TextUtils.isEmpty(v5Var.r0())) {
            C((String) kq.q.l(v5Var.o0()), OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, null, null, null);
            return;
        }
        String str = (String) kq.q.l(v5Var.o0());
        a().w().b("Fetching remote configuration", str);
        com.google.android.gms.internal.measurement.f5 f5VarW = D0().w(str);
        String strY = D0().y(str);
        f2.a aVar = null;
        if (f5VarW != null) {
            if (!TextUtils.isEmpty(strY)) {
                aVar = new f2.a();
                aVar.put("If-Modified-Since", strY);
            }
            String strZ = D0().z(str);
            if (!TextUtils.isEmpty(strZ)) {
                if (aVar == null) {
                    aVar = new f2.a();
                }
                aVar.put("If-None-Match", strZ);
            }
        }
        this.f16530t = true;
        E0().o(v5Var, aVar, new r5() { // from class: com.google.android.gms.measurement.internal.od
            @Override // com.google.android.gms.measurement.internal.r5
            public final /* synthetic */ void a(String str2, int i11, Throwable th2, byte[] bArr, Map map) {
                this.f16475a.C(str2, i11, th2, bArr, map);
            }
        });
    }

    public final m B0() {
        return ((w6) kq.q.l(this.f16522l)).w();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void C(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map r11) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.pd.C(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    public final cd C0() {
        return this.f16520j;
    }

    final void D(Runnable runnable) {
        b().h();
        if (this.f16526p == null) {
            this.f16526p = new ArrayList();
        }
        this.f16526p.add(runnable);
    }

    public final o6 D0() {
        o6 o6Var = this.f16511a;
        Y(o6Var);
        return o6Var;
    }

    final void E() {
        b().h();
        O0();
        if (this.f16524n) {
            return;
        }
        this.f16524n = true;
        if (a0()) {
            FileChannel fileChannel = this.f16534x;
            b().h();
            int i11 = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                a().o().a("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int i12 = fileChannel.read(byteBufferAllocate);
                    if (i12 == 4) {
                        byteBufferAllocate.flip();
                        i11 = byteBufferAllocate.getInt();
                    } else if (i12 != -1) {
                        a().r().b("Unexpected data length. Bytes read", Integer.valueOf(i12));
                    }
                } catch (IOException e11) {
                    a().o().b("Failed to read from channel", e11);
                }
            }
            int iT = this.f16522l.L().t();
            b().h();
            if (i11 > iT) {
                a().o().c("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i11), Integer.valueOf(iT));
                return;
            }
            if (i11 < iT) {
                FileChannel fileChannel2 = this.f16534x;
                b().h();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    a().o().a("Bad channel to read from");
                } else {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                    byteBufferAllocate2.putInt(iT);
                    byteBufferAllocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        fileChannel2.write(byteBufferAllocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            a().o().b("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        a().w().c("Storage version upgraded. Previous, current version", Integer.valueOf(i11), Integer.valueOf(iT));
                        return;
                    } catch (IOException e12) {
                        a().o().b("Failed to write to channel", e12);
                    }
                }
                a().o().c("Storage version upgrade failed. Previous, current version", Integer.valueOf(i11), Integer.valueOf(iT));
            }
        }
    }

    public final u5 E0() {
        u5 u5Var = this.f16512b;
        Y(u5Var);
        return u5Var;
    }

    public final u F0() {
        u uVar = this.f16513c;
        Y(uVar);
        return uVar;
    }

    public final x5 G0() {
        x5 x5Var = this.f16514d;
        if (x5Var != null) {
            return x5Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final uc H0() {
        uc ucVar = this.f16515e;
        Y(ucVar);
        return ucVar;
    }

    public final e I0() {
        e eVar = this.f16516f;
        Y(eVar);
        return eVar;
    }

    public final ba J0() {
        ba baVar = this.f16518h;
        Y(baVar);
        return baVar;
    }

    public final td K0() {
        td tdVar = this.f16517g;
        Y(tdVar);
        return tdVar;
    }

    public final xb L0() {
        return this.f16519i;
    }

    public final i5 M0() {
        return this.f16522l.D();
    }

    public final yd N0() {
        return ((w6) kq.q.l(this.f16522l)).C();
    }

    final void O0() {
        if (!this.f16523m.get()) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    final void P0(ae aeVar) {
        b().h();
        O0();
        String str = aeVar.f15893a;
        kq.q.f(str);
        d8 d8VarF = d8.f(aeVar.f15911x, aeVar.D);
        g(str);
        a().w().c("Setting storage consent for package", str, d8VarF);
        f(str, d8VarF);
    }

    final void Q0(ae aeVar) {
        b().h();
        O0();
        String str = aeVar.f15893a;
        kq.q.f(str);
        y yVarG = y.g(aeVar.E);
        a().w().c("Setting DMA consent for package", str, yVarG);
        b().h();
        O0();
        mr.q qVarC = y.h(S0(str), 100).c();
        this.C.put(str, yVarG);
        F0().V(str, yVarG);
        mr.q qVarC2 = y.h(S0(str), 100).c();
        b().h();
        O0();
        mr.q qVar = mr.q.DENIED;
        boolean z11 = qVarC == qVar && qVarC2 == mr.q.GRANTED;
        boolean z12 = qVarC == mr.q.GRANTED && qVarC2 == qVar;
        if (z11 || z12) {
            a().w().b("Generated _dcu event for", str);
            Bundle bundle = new Bundle();
            if (F0().L0(h(), str, false, false, false, false, false, false, false).f16542f < B0().E(str, c5.f16014n0)) {
                bundle.putLong("_r", 1L);
                a().w().c("_dcu realtime event count", str, Long.valueOf(F0().L0(h(), str, false, false, false, false, false, true, false).f16542f));
            }
            this.J.a(str, "_dcu", bundle);
        }
    }

    final y R0(String str) {
        b().h();
        O0();
        Map map = this.C;
        y yVar = (y) map.get(str);
        if (yVar != null) {
            return yVar;
        }
        y yVarU = F0().U(str);
        map.put(str, yVarU);
        return yVarU;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    final Bundle S0(String str) {
        b().h();
        O0();
        if (D0().R(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        d8 d8VarG = g(str);
        bundle.putAll(d8VarG.n());
        bundle.putAll(T0(str, R0(str), d8VarG, new o()).f());
        wd wdVarB0 = F0().B0(str, "_npa");
        bundle.putString("ad_personalization", 1 != (wdVarB0 != null ? wdVarB0.f16858e.equals(1L) : I(str, new o())) ? "granted" : "denied");
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final com.google.android.gms.measurement.internal.y T0(java.lang.String r10, com.google.android.gms.measurement.internal.y r11, com.google.android.gms.measurement.internal.d8 r12, com.google.android.gms.measurement.internal.o r13) {
        /*
            r9 = this;
            com.google.android.gms.measurement.internal.o6 r0 = r9.D0()
            com.google.android.gms.internal.measurement.z4 r0 = r0.R(r10)
            java.lang.String r1 = "-"
            r2 = 90
            if (r0 != 0) goto L31
            mr.q r10 = r11.c()
            mr.q r12 = mr.q.DENIED
            if (r10 != r12) goto L20
            int r2 = r11.b()
            mr.r r10 = mr.r.AD_USER_DATA
            r13.b(r10, r2)
            goto L27
        L20:
            mr.r r10 = mr.r.AD_USER_DATA
            com.google.android.gms.measurement.internal.n r11 = com.google.android.gms.measurement.internal.n.FAILSAFE
            r13.c(r10, r11)
        L27:
            com.google.android.gms.measurement.internal.y r10 = new com.google.android.gms.measurement.internal.y
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r10.<init>(r11, r2, r12, r1)
            return r10
        L31:
            mr.q r0 = r11.c()
            mr.q r3 = mr.q.GRANTED
            if (r0 == r3) goto L85
            mr.q r4 = mr.q.DENIED
            if (r0 != r4) goto L3e
            goto L85
        L3e:
            mr.q r11 = mr.q.POLICY
            if (r0 != r11) goto L55
            com.google.android.gms.measurement.internal.o6 r11 = r9.f16511a
            mr.r r0 = mr.r.AD_USER_DATA
            mr.q r11 = r11.m(r10, r0)
            mr.q r5 = mr.q.UNINITIALIZED
            if (r11 == r5) goto L55
            com.google.android.gms.measurement.internal.n r12 = com.google.android.gms.measurement.internal.n.REMOTE_ENFORCED_DEFAULT
            r13.c(r0, r12)
            r0 = r11
            goto L8e
        L55:
            com.google.android.gms.measurement.internal.o6 r11 = r9.f16511a
            mr.r r0 = mr.r.AD_USER_DATA
            mr.r r5 = r11.Q(r10, r0)
            mr.q r12 = r12.p()
            r6 = 1
            if (r12 == r3) goto L66
            if (r12 != r4) goto L68
        L66:
            r7 = r6
            goto L69
        L68:
            r7 = 0
        L69:
            mr.r r8 = mr.r.AD_STORAGE
            if (r5 != r8) goto L76
            if (r7 == 0) goto L76
            com.google.android.gms.measurement.internal.n r11 = com.google.android.gms.measurement.internal.n.REMOTE_DELEGATION
            r13.c(r0, r11)
            r0 = r12
            goto L8e
        L76:
            com.google.android.gms.measurement.internal.n r12 = com.google.android.gms.measurement.internal.n.REMOTE_DEFAULT
            r13.c(r0, r12)
            boolean r11 = r11.P(r10, r0)
            if (r6 == r11) goto L83
            r0 = r4
            goto L8e
        L83:
            r0 = r3
            goto L8e
        L85:
            int r2 = r11.b()
            mr.r r11 = mr.r.AD_USER_DATA
            r13.b(r11, r2)
        L8e:
            com.google.android.gms.measurement.internal.o6 r11 = r9.f16511a
            boolean r11 = r11.S(r10)
            com.google.android.gms.measurement.internal.o6 r12 = r9.D0()
            java.util.SortedSet r10 = r12.T(r10)
            mr.q r12 = mr.q.DENIED
            if (r0 == r12) goto Lbb
            boolean r12 = r10.isEmpty()
            if (r12 == 0) goto La7
            goto Lbb
        La7:
            com.google.android.gms.measurement.internal.y r12 = new com.google.android.gms.measurement.internal.y
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
            java.lang.String r1 = ""
            if (r11 == 0) goto Lb7
            java.lang.String r1 = android.text.TextUtils.join(r1, r10)
        Lb7:
            r12.<init>(r13, r2, r0, r1)
            return r12
        Lbb:
            com.google.android.gms.measurement.internal.y r10 = new com.google.android.gms.measurement.internal.y
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            r10.<init>(r12, r2, r11, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.pd.T0(java.lang.String, com.google.android.gms.measurement.internal.y, com.google.android.gms.measurement.internal.d8, com.google.android.gms.measurement.internal.o):com.google.android.gms.measurement.internal.y");
    }

    @Override // com.google.android.gms.measurement.internal.b8
    public final p5 a() {
        return ((w6) kq.q.l(this.f16522l)).a();
    }

    final boolean a0() {
        b().h();
        FileLock fileLock = this.f16533w;
        if (fileLock != null && fileLock.isValid()) {
            a().w().a("Storage concurrent access okay");
            return true;
        }
        this.f16513c.f16952a.w();
        File filesDir = this.f16522l.d().getFilesDir();
        com.google.android.gms.internal.measurement.x0.a();
        int i11 = com.google.android.gms.internal.measurement.d1.f15319b;
        try {
            FileChannel channel = new RandomAccessFile(new File(new File(filesDir, "google_app_measurement.db").getPath()), "rw").getChannel();
            this.f16534x = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.f16533w = fileLockTryLock;
            if (fileLockTryLock != null) {
                a().w().a("Storage concurrent access okay");
                return true;
            }
            a().o().a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e11) {
            a().o().b("Failed to acquire storage lock", e11);
            return false;
        } catch (IOException e12) {
            a().o().b("Failed to access storage lock file", e12);
            return false;
        } catch (OverlappingFileLockException e13) {
            a().r().b("Storage lock already acquired", e13);
            return false;
        }
    }

    @Override // com.google.android.gms.measurement.internal.b8
    public final s6 b() {
        return ((w6) kq.q.l(this.f16522l)).b();
    }

    final void b0(ae aeVar) {
        if (this.f16535y != null) {
            ArrayList arrayList = new ArrayList();
            this.f16536z = arrayList;
            arrayList.addAll(this.f16535y);
        }
        u uVarF0 = F0();
        String str = (String) kq.q.l(aeVar.f15893a);
        kq.q.f(str);
        uVarF0.h();
        uVarF0.j();
        try {
            SQLiteDatabase sQLiteDatabaseU0 = uVarF0.u0();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseU0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseU0.delete("events", "app_id=?", strArr) + sQLiteDatabaseU0.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseU0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseU0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseU0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseU0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseU0.delete("queue", "app_id=?", strArr) + sQLiteDatabaseU0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseU0.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseU0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseU0.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseU0.delete("upload_queue", "app_id=?", strArr);
            me.a();
            w6 w6Var = uVarF0.f16952a;
            if (w6Var.w().H(null, c5.f16001i1)) {
                iDelete += sQLiteDatabaseU0.delete("no_data_mode_events", "app_id=?", strArr);
            }
            if (iDelete > 0) {
                w6Var.a().w().c("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e11) {
            uVarF0.f16952a.a().o().c("Error resetting analytics data. appId, error", p5.x(str), e11);
        }
        if (aeVar.f15900h) {
            h0(aeVar);
        }
    }

    @Override // com.google.android.gms.measurement.internal.b8
    public final f c() {
        return this.f16522l.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void c0(com.google.android.gms.measurement.internal.ud r22, com.google.android.gms.measurement.internal.ae r23) {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.pd.c0(com.google.android.gms.measurement.internal.ud, com.google.android.gms.measurement.internal.ae):void");
    }

    @Override // com.google.android.gms.measurement.internal.b8
    public final Context d() {
        return this.f16522l.d();
    }

    final void d0(String str, ae aeVar) {
        b().h();
        O0();
        if (X(aeVar)) {
            if (!aeVar.f15900h) {
                o0(aeVar);
                return;
            }
            Boolean boolZ = Z(aeVar);
            if ("_npa".equals(str) && boolZ != null) {
                a().v().a("Falling back to manifest metadata value for ad personalization");
                c0(new ud("_npa", e().a(), Long.valueOf(true != boolZ.booleanValue() ? 0L : 1L), "auto"), aeVar);
                return;
            }
            n5 n5VarV = a().v();
            w6 w6Var = this.f16522l;
            n5VarV.b("Removing user property", w6Var.D().c(str));
            F0().r0();
            try {
                o0(aeVar);
                if ("_id".equals(str)) {
                    F0().z0((String) kq.q.l(aeVar.f15893a), "_lair");
                }
                F0().z0((String) kq.q.l(aeVar.f15893a), str);
                F0().s0();
                a().v().b("User property removed", w6Var.D().c(str));
                F0().t0();
            } catch (Throwable th2) {
                F0().t0();
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.b8
    public final com.google.android.gms.common.util.e e() {
        return ((w6) kq.q.l(this.f16522l)).e();
    }

    final void e0() {
        this.f16528r++;
    }

    final void f(String str, d8 d8Var) {
        b().h();
        O0();
        this.B.put(str, d8Var);
        F0().L(str, d8Var);
    }

    final void f0() {
        this.f16529s++;
    }

    final d8 g(String str) {
        d8 d8Var = d8.f16089c;
        b().h();
        O0();
        d8 d8VarJ = (d8) this.B.get(str);
        if (d8VarJ == null) {
            d8VarJ = F0().J(str);
            if (d8VarJ == null) {
                d8VarJ = d8.f16089c;
            }
            f(str, d8VarJ);
        }
        return d8VarJ;
    }

    final w6 g0() {
        return this.f16522l;
    }

    final long h() {
        long jA = e().a();
        xb xbVar = this.f16519i;
        xbVar.j();
        xbVar.h();
        a6 a6Var = xbVar.f16890j;
        long jA2 = a6Var.a();
        if (jA2 == 0) {
            jA2 = ((long) xbVar.f16952a.C().q0().nextInt(86400000)) + 1;
            a6Var.b(jA2);
        }
        return ((((jA + jA2) / 1000) / 60) / 60) / 24;
    }

    final void h0(ae aeVar) {
        long j11;
        long j12;
        c0 c0VarV0;
        boolean z11;
        String str;
        PackageInfo packageInfoE;
        ApplicationInfo applicationInfoC;
        long j13;
        boolean z12;
        b().h();
        O0();
        kq.q.l(aeVar);
        String str2 = aeVar.f15893a;
        kq.q.f(str2);
        if (X(aeVar)) {
            v5 v5VarJ0 = F0().J0(str2);
            if (v5VarJ0 != null && TextUtils.isEmpty(v5VarJ0.r0()) && !TextUtils.isEmpty(aeVar.f15894b)) {
                v5VarJ0.i(0L);
                F0().K0(v5VarJ0, false, false);
                D0().B(str2);
            }
            if (!aeVar.f15900h) {
                o0(aeVar);
                return;
            }
            long jA = aeVar.f15904l;
            if (jA == 0) {
                jA = e().a();
            }
            long j14 = jA;
            int i11 = aeVar.f15905m;
            if (i11 != 0 && i11 != 1) {
                a().r().c("Incorrect app type, assuming installed app. appId, appType", p5.x(str2), Integer.valueOf(i11));
                i11 = 0;
            }
            F0().r0();
            try {
                wd wdVarB0 = F0().B0(str2, "_npa");
                Boolean boolZ = Z(aeVar);
                if (wdVarB0 != null && !"auto".equals(wdVarB0.f16855b)) {
                    j11 = j14;
                    j12 = 1;
                } else if (boolZ != null) {
                    ud udVar = new ud("_npa", j14, Long.valueOf(true != boolZ.booleanValue() ? 0L : 1L), "auto");
                    j12 = 1;
                    j11 = j14;
                    if (wdVarB0 == null || !wdVarB0.f16858e.equals(udVar.f16727d)) {
                        c0(udVar, aeVar);
                    }
                } else {
                    j11 = j14;
                    j12 = 1;
                    if (wdVarB0 != null) {
                        d0("_npa", aeVar);
                    }
                }
                if (B0().H(null, c5.f15983c1)) {
                    n0(aeVar, aeVar.N);
                } else {
                    n0(aeVar, j11);
                }
                o0(aeVar);
                if (i11 == 0) {
                    c0VarV0 = F0().v0(str2, "_f");
                    z11 = false;
                } else {
                    c0VarV0 = F0().v0(str2, "_v");
                    z11 = true;
                }
                if (c0VarV0 == null) {
                    long j15 = ((j11 / 3600000) + j12) * 3600000;
                    if (z11) {
                        long j16 = j11;
                        c0(new ud("_fvt", j16, Long.valueOf(j15), "auto"), aeVar);
                        b().h();
                        O0();
                        Bundle bundle = new Bundle();
                        bundle.putLong("_c", 1L);
                        bundle.putLong("_r", 1L);
                        bundle.putLong("_et", 1L);
                        if (aeVar.f15907o) {
                            bundle.putLong("_dac", 1L);
                        }
                        if (B0().H(null, c5.f16007k1)) {
                            bundle.putLong("_elt", e().a());
                        }
                        j(new g0("_v", new e0(bundle), "auto", j16), aeVar);
                    } else {
                        Long lValueOf = Long.valueOf(j15);
                        long j17 = j11;
                        c0(new ud("_fot", j17, lValueOf, "auto"), aeVar);
                        b().h();
                        g6 g6Var = (g6) kq.q.l(this.f16521k);
                        if (str2 == null || str2.isEmpty()) {
                            str = "_elt";
                            g6Var.f16207a.a().s().a("Install Referrer Reporter was called with invalid app package name");
                        } else {
                            w6 w6Var = g6Var.f16207a;
                            w6Var.b().h();
                            if (g6Var.a()) {
                                f6 f6Var = new f6(g6Var, str2);
                                w6Var.b().h();
                                Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                str = "_elt";
                                intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                PackageManager packageManager = w6Var.d().getPackageManager();
                                if (packageManager == null) {
                                    w6Var.a().s().a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                } else {
                                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                        w6Var.a().u().a("Play Service for fetching Install Referrer is unavailable on device");
                                    } else {
                                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                        if (serviceInfo != null) {
                                            String str3 = serviceInfo.packageName;
                                            if (serviceInfo.name != null && "com.android.vending".equals(str3) && g6Var.a()) {
                                                try {
                                                    w6Var.a().w().b("Install Referrer Service is", pq.a.b().a(w6Var.d(), new Intent(intent), f6Var, 1) ? "available" : "not available");
                                                } catch (RuntimeException e11) {
                                                    g6Var.f16207a.a().o().b("Exception occurred while binding to Install Referrer Service", e11.getMessage());
                                                }
                                            } else {
                                                w6Var.a().r().a("Play Store version 8.3.73 or higher required for Install Referrer");
                                            }
                                        }
                                    }
                                }
                            } else {
                                w6Var.a().u().a("Install Referrer Reporter is not available");
                                str = "_elt";
                            }
                        }
                        b().h();
                        O0();
                        Bundle bundle2 = new Bundle();
                        long j18 = j12;
                        bundle2.putLong("_c", j18);
                        bundle2.putLong("_r", j18);
                        bundle2.putLong("_uwa", 0L);
                        bundle2.putLong("_pfo", 0L);
                        bundle2.putLong("_sys", 0L);
                        bundle2.putLong("_sysu", 0L);
                        bundle2.putLong("_et", j18);
                        if (aeVar.f15907o) {
                            bundle2.putLong("_dac", j18);
                        }
                        String str4 = (String) kq.q.l(aeVar.f15893a);
                        u uVarF0 = F0();
                        kq.q.f(str4);
                        uVarF0.h();
                        uVarF0.j();
                        long jZ = uVarF0.z(str4, "first_open_count");
                        w6 w6Var2 = this.f16522l;
                        if (w6Var2.d().getPackageManager() == null) {
                            a().o().b("PackageManager is null, first open report might be inaccurate. appId", p5.x(str4));
                        } else {
                            try {
                                packageInfoE = rq.d.a(w6Var2.d()).e(str4, 0);
                            } catch (PackageManager.NameNotFoundException e12) {
                                a().o().c("Package info is null, first open report might be inaccurate. appId", p5.x(str4), e12);
                                packageInfoE = null;
                            }
                            if (packageInfoE != null) {
                                long j19 = packageInfoE.firstInstallTime;
                                if (j19 != 0) {
                                    if (j19 != packageInfoE.lastUpdateTime) {
                                        if (!B0().H(null, c5.J0)) {
                                            bundle2.putLong("_uwa", 1L);
                                        } else if (jZ == 0) {
                                            bundle2.putLong("_uwa", 1L);
                                            jZ = 0;
                                        }
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    c0(new ud("_fi", j17, Long.valueOf(true != z12 ? 0L : 1L), "auto"), aeVar);
                                }
                            }
                            try {
                                applicationInfoC = rq.d.a(this.f16522l.d()).c(str4, 0);
                            } catch (PackageManager.NameNotFoundException e13) {
                                a().o().c("Application info is null, first open report might be inaccurate. appId", p5.x(str4), e13);
                                applicationInfoC = null;
                            }
                            if (applicationInfoC != null) {
                                if ((applicationInfoC.flags & 1) != 0) {
                                    j13 = 1;
                                    bundle2.putLong("_sys", 1L);
                                } else {
                                    j13 = 1;
                                }
                                if ((applicationInfoC.flags & 128) != 0) {
                                    bundle2.putLong("_sysu", j13);
                                }
                            }
                        }
                        if (jZ >= 0) {
                            bundle2.putLong("_pfo", jZ);
                        }
                        if (B0().H(null, c5.f16007k1)) {
                            bundle2.putLong(str, e().a());
                        }
                        j(new g0("_f", new e0(bundle2), "auto", j17), aeVar);
                    }
                } else {
                    long j21 = j11;
                    if (aeVar.f15901i) {
                        j(new g0("_cd", new e0(new Bundle()), "auto", j21), aeVar);
                    }
                }
                F0().s0();
                F0().t0();
            } catch (Throwable th2) {
                F0().t0();
                throw th2;
            }
        }
    }

    final void i(g0 g0Var, String str) {
        v5 v5VarJ0 = F0().J0(str);
        if (v5VarJ0 == null || TextUtils.isEmpty(v5VarJ0.D0())) {
            a().v().b("No app data available; dropping event", str);
            return;
        }
        Boolean boolT = T(v5VarJ0);
        if (boolT == null) {
            if (!"_ui".equals(g0Var.f16198a)) {
                a().r().b("Could not find package. appId", p5.x(str));
            }
        } else if (!boolT.booleanValue()) {
            a().o().b("App version does not match; dropping event. appId", p5.x(str));
            return;
        }
        j(g0Var, new ae(str, v5VarJ0.r0(), v5VarJ0.D0(), v5VarJ0.F0(), v5VarJ0.H0(), v5VarJ0.J0(), v5VarJ0.L0(), (String) null, v5VarJ0.d(), false, v5VarJ0.x0(), 0L, 0, v5VarJ0.P(), false, v5VarJ0.R(), v5VarJ0.b(), v5VarJ0.T(), g(str).l(), "", (String) null, v5VarJ0.V(), v5VarJ0.X(), g(str).b(), R0(str).e(), v5VarJ0.b0(), v5VarJ0.j0(), v5VarJ0.l0(), v5VarJ0.I(), 0L, v5VarJ0.M()));
    }

    final void i0(ae aeVar) throws Throwable {
        b().h();
        O0();
        kq.q.l(aeVar);
        String str = aeVar.f15893a;
        kq.q.f(str);
        int i11 = 0;
        if (B0().H(null, c5.A0)) {
            long jA = e().a();
            int iE = B0().E(null, c5.f16003j0);
            B0();
            long jN = jA - m.n();
            while (i11 < iE && M(null, jN)) {
                i11++;
            }
        } else {
            B0();
            long jP = m.p();
            while (i11 < jP && M(str, 0L)) {
                i11++;
            }
        }
        if (B0().H(null, c5.B0)) {
            b().h();
            v0();
        }
        if (this.f16520j.j(str, com.google.android.gms.internal.measurement.j7.a(aeVar.Q))) {
            a().w().b("[sgtm] Going background, trigger client side upload. appId", str);
            s(str, e().a());
        }
    }

    final void j(g0 g0Var, ae aeVar) {
        String str = aeVar.f15893a;
        kq.q.f(str);
        q5 q5VarA = q5.a(g0Var);
        N0().w(q5VarA.f16552d, F0().G(str));
        N0().u(q5VarA, B0().w(str));
        g0 g0VarB = q5VarA.b();
        if (!B0().H(null, c5.f15995g1) && "_cmp".equals(g0VarB.f16198a)) {
            e0 e0Var = g0VarB.f16199b;
            if ("referrer API v2".equals(e0Var.w("_cis"))) {
                String strW = e0Var.w("gclid");
                if (!TextUtils.isEmpty(strW)) {
                    c0(new ud("_lgclid", g0VarB.f16201d, strW, "auto"), aeVar);
                }
            }
        }
        k(g0VarB, aeVar);
    }

    final void j0(i iVar) {
        ae aeVarU = U((String) kq.q.l(iVar.f16258a));
        if (aeVarU != null) {
            k0(iVar, aeVarU);
        }
    }

    final void k(g0 g0Var, ae aeVar) {
        g0 g0Var2;
        List<i> listI0;
        List<i> listI02;
        List<i> listI03;
        String str;
        kq.q.l(aeVar);
        String str2 = aeVar.f15893a;
        kq.q.f(str2);
        b().h();
        O0();
        long j11 = g0Var.f16201d;
        q5 q5VarA = q5.a(g0Var);
        b().h();
        yd.k0((this.F == null || (str = this.G) == null || !str.equals(str2)) ? null : this.F, q5VarA.f16552d, false);
        g0 g0VarB = q5VarA.b();
        K0();
        if (td.p(g0VarB, aeVar)) {
            if (!aeVar.f15900h) {
                o0(aeVar);
                return;
            }
            List list = aeVar.f15910r;
            if (list != null) {
                String str3 = g0VarB.f16198a;
                if (!list.contains(str3)) {
                    a().v().d("Dropping non-safelisted event. appId, event name, origin", str2, g0VarB.f16198a, g0VarB.f16200c);
                    return;
                } else {
                    Bundle bundleA = g0VarB.f16199b.A();
                    bundleA.putLong("ga_safelisted", 1L);
                    g0Var2 = new g0(str3, new e0(bundleA), g0VarB.f16200c, g0VarB.f16201d);
                }
            } else {
                g0Var2 = g0VarB;
            }
            F0().r0();
            try {
                String str4 = g0Var2.f16198a;
                if ("_s".equals(str4) && !F0().C(str2, "_s") && g0Var2.f16199b.g("_sid").longValue() != 0) {
                    if (F0().C(str2, "_f") || F0().C(str2, "_v")) {
                        F0().I(str2, null, "_sid", l(str2, g0Var2));
                    } else {
                        F0().I(str2, Long.valueOf(e().a() - 15000), "_sid", l(str2, g0Var2));
                    }
                }
                u uVarF0 = F0();
                kq.q.f(str2);
                uVarF0.h();
                uVarF0.j();
                if (j11 < 0) {
                    uVarF0.f16952a.a().r().c("Invalid time querying timed out conditional properties", p5.x(str2), Long.valueOf(j11));
                    listI0 = Collections.EMPTY_LIST;
                } else {
                    listI0 = uVarF0.I0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j11)});
                }
                for (i iVar : listI0) {
                    if (iVar != null) {
                        a().w().d("User property timed out", iVar.f16258a, this.f16522l.D().c(iVar.f16260c.f16725b), iVar.f16260c.f());
                        g0 g0Var3 = iVar.f16264g;
                        if (g0Var3 != null) {
                            m(new g0(g0Var3, j11), aeVar);
                        }
                        F0().G0(str2, iVar.f16260c.f16725b);
                    }
                }
                u uVarF02 = F0();
                kq.q.f(str2);
                uVarF02.h();
                uVarF02.j();
                if (j11 < 0) {
                    uVarF02.f16952a.a().r().c("Invalid time querying expired conditional properties", p5.x(str2), Long.valueOf(j11));
                    listI02 = Collections.EMPTY_LIST;
                } else {
                    listI02 = uVarF02.I0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j11)});
                }
                ArrayList arrayList = new ArrayList(listI02.size());
                for (i iVar2 : listI02) {
                    if (iVar2 != null) {
                        a().w().d("User property expired", iVar2.f16258a, this.f16522l.D().c(iVar2.f16260c.f16725b), iVar2.f16260c.f());
                        F0().z0(str2, iVar2.f16260c.f16725b);
                        g0 g0Var4 = iVar2.f16268k;
                        if (g0Var4 != null) {
                            arrayList.add(g0Var4);
                        }
                        F0().G0(str2, iVar2.f16260c.f16725b);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m(new g0((g0) it.next(), j11), aeVar);
                }
                u uVarF03 = F0();
                kq.q.f(str2);
                kq.q.f(str4);
                uVarF03.h();
                uVarF03.j();
                if (j11 < 0) {
                    w6 w6Var = uVarF03.f16952a;
                    w6Var.a().r().d("Invalid time querying triggered conditional properties", p5.x(str2), w6Var.D().a(str4), Long.valueOf(j11));
                    listI03 = Collections.EMPTY_LIST;
                } else {
                    listI03 = uVarF03.I0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str4, String.valueOf(j11)});
                }
                ArrayList arrayList2 = new ArrayList(listI03.size());
                for (i iVar3 : listI03) {
                    if (iVar3 != null) {
                        ud udVar = iVar3.f16260c;
                        wd wdVar = new wd((String) kq.q.l(iVar3.f16258a), iVar3.f16259b, udVar.f16725b, j11, kq.q.l(udVar.f()));
                        if (F0().A0(wdVar)) {
                            a().w().d("User property triggered", iVar3.f16258a, this.f16522l.D().c(wdVar.f16856c), wdVar.f16858e);
                        } else {
                            a().o().d("Too many active user properties, ignoring", p5.x(iVar3.f16258a), this.f16522l.D().c(wdVar.f16856c), wdVar.f16858e);
                        }
                        g0 g0Var5 = iVar3.f16266i;
                        if (g0Var5 != null) {
                            arrayList2.add(g0Var5);
                        }
                        iVar3.f16260c = new ud(wdVar);
                        iVar3.f16262e = true;
                        F0().E0(iVar3);
                    }
                }
                m(g0Var2, aeVar);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    m(new g0((g0) it2.next(), j11), aeVar);
                }
                F0().s0();
                F0().t0();
            } catch (Throwable th2) {
                F0().t0();
                throw th2;
            }
        }
    }

    final void k0(i iVar, ae aeVar) {
        kq.q.l(iVar);
        kq.q.f(iVar.f16258a);
        kq.q.l(iVar.f16259b);
        kq.q.l(iVar.f16260c);
        kq.q.f(iVar.f16260c.f16725b);
        b().h();
        O0();
        if (X(aeVar)) {
            if (!aeVar.f15900h) {
                o0(aeVar);
                return;
            }
            i iVar2 = new i(iVar);
            boolean z11 = false;
            iVar2.f16262e = false;
            F0().r0();
            try {
                i iVarF0 = F0().F0((String) kq.q.l(iVar2.f16258a), iVar2.f16260c.f16725b);
                if (iVarF0 != null && !iVarF0.f16259b.equals(iVar2.f16259b)) {
                    a().r().d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.f16522l.D().c(iVar2.f16260c.f16725b), iVar2.f16259b, iVarF0.f16259b);
                }
                if (iVarF0 != null && iVarF0.f16262e) {
                    iVar2.f16259b = iVarF0.f16259b;
                    iVar2.f16261d = iVarF0.f16261d;
                    iVar2.f16265h = iVarF0.f16265h;
                    iVar2.f16263f = iVarF0.f16263f;
                    iVar2.f16266i = iVarF0.f16266i;
                    iVar2.f16262e = true;
                    ud udVar = iVar2.f16260c;
                    iVar2.f16260c = new ud(udVar.f16725b, iVarF0.f16260c.f16726c, udVar.f(), iVarF0.f16260c.f16729f);
                } else if (TextUtils.isEmpty(iVar2.f16263f)) {
                    ud udVar2 = iVar2.f16260c;
                    iVar2.f16260c = new ud(udVar2.f16725b, iVar2.f16261d, udVar2.f(), iVar2.f16260c.f16729f);
                    iVar2.f16262e = true;
                    z11 = true;
                }
                if (iVar2.f16262e) {
                    ud udVar3 = iVar2.f16260c;
                    wd wdVar = new wd((String) kq.q.l(iVar2.f16258a), iVar2.f16259b, udVar3.f16725b, udVar3.f16726c, kq.q.l(udVar3.f()));
                    if (F0().A0(wdVar)) {
                        a().v().d("User property updated immediately", iVar2.f16258a, this.f16522l.D().c(wdVar.f16856c), wdVar.f16858e);
                    } else {
                        a().o().d("(2)Too many active user properties, ignoring", p5.x(iVar2.f16258a), this.f16522l.D().c(wdVar.f16856c), wdVar.f16858e);
                    }
                    if (z11 && iVar2.f16266i != null) {
                        m(new g0(iVar2.f16266i, iVar2.f16261d), aeVar);
                    }
                }
                if (F0().E0(iVar2)) {
                    a().v().d("Conditional property added", iVar2.f16258a, this.f16522l.D().c(iVar2.f16260c.f16725b), iVar2.f16260c.f());
                } else {
                    a().o().d("Too many conditional properties, ignoring", p5.x(iVar2.f16258a), this.f16522l.D().c(iVar2.f16260c.f16725b), iVar2.f16260c.f());
                }
                F0().s0();
                F0().t0();
            } catch (Throwable th2) {
                F0().t0();
                throw th2;
            }
        }
    }

    final Bundle l(String str, g0 g0Var) {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", g0Var.f16199b.g("_sid").longValue());
        wd wdVarB0 = F0().B0(str, "_sno");
        if (wdVarB0 != null) {
            Object obj = wdVarB0.f16858e;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    final void l0(i iVar) {
        ae aeVarU = U((String) kq.q.l(iVar.f16258a));
        if (aeVarU != null) {
            m0(iVar, aeVarU);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0366 A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018d A[PHI: r28 r29
      0x018d: PHI (r28v6 java.lang.String) = (r28v1 java.lang.String), (r28v1 java.lang.String), (r28v7 java.lang.String) binds: [B:70:0x020c, B:72:0x021a, B:52:0x0189] A[DONT_GENERATE, DONT_INLINE]
      0x018d: PHI (r29v6 java.lang.String) = (r29v1 java.lang.String), (r29v1 java.lang.String), (r29v7 java.lang.String) binds: [B:70:0x020c, B:72:0x021a, B:52:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019d A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fc A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020e A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0306 A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void m(com.google.android.gms.measurement.internal.g0 r45, com.google.android.gms.measurement.internal.ae r46) {
        /*
            Method dump skipped, instruction units count: 2923
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.pd.m(com.google.android.gms.measurement.internal.g0, com.google.android.gms.measurement.internal.ae):void");
    }

    final void m0(i iVar, ae aeVar) {
        kq.q.l(iVar);
        kq.q.f(iVar.f16258a);
        kq.q.l(iVar.f16260c);
        kq.q.f(iVar.f16260c.f16725b);
        b().h();
        O0();
        if (X(aeVar)) {
            if (!aeVar.f15900h) {
                o0(aeVar);
                return;
            }
            F0().r0();
            try {
                o0(aeVar);
                String str = (String) kq.q.l(iVar.f16258a);
                i iVarF0 = F0().F0(str, iVar.f16260c.f16725b);
                if (iVarF0 != null) {
                    a().v().c("Removing conditional user property", iVar.f16258a, this.f16522l.D().c(iVar.f16260c.f16725b));
                    F0().G0(str, iVar.f16260c.f16725b);
                    if (iVarF0.f16262e) {
                        F0().z0(str, iVar.f16260c.f16725b);
                    }
                    g0 g0Var = iVar.f16268k;
                    if (g0Var != null) {
                        e0 e0Var = g0Var.f16199b;
                        m((g0) kq.q.l(N0().R(str, ((g0) kq.q.l(g0Var)).f16198a, e0Var != null ? e0Var.A() : null, iVarF0.f16259b, g0Var.f16201d, true, true)), aeVar);
                    }
                } else {
                    a().r().c("Conditional user property doesn't exist", p5.x(iVar.f16258a), this.f16522l.D().c(iVar.f16260c.f16725b));
                }
                F0().s0();
                F0().t0();
            } catch (Throwable th2) {
                F0().t0();
                throw th2;
            }
        }
    }

    final void n(v5 v5Var, com.google.android.gms.internal.measurement.y6 y6Var) {
        com.google.android.gms.internal.measurement.q7 q7Var;
        b().h();
        O0();
        o oVarD = o.d(y6Var.Y());
        String strO0 = v5Var.o0();
        b().h();
        O0();
        d8 d8VarG = g(strO0);
        mr.q qVar = mr.q.UNINITIALIZED;
        int iOrdinal = d8VarG.p().ordinal();
        if (iOrdinal == 1) {
            oVarD.c(mr.r.AD_STORAGE, n.REMOTE_ENFORCED_DEFAULT);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            oVarD.b(mr.r.AD_STORAGE, d8VarG.b());
        } else {
            oVarD.c(mr.r.AD_STORAGE, n.FAILSAFE);
        }
        int iOrdinal2 = d8VarG.q().ordinal();
        if (iOrdinal2 == 1) {
            oVarD.c(mr.r.ANALYTICS_STORAGE, n.REMOTE_ENFORCED_DEFAULT);
        } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
            oVarD.b(mr.r.ANALYTICS_STORAGE, d8VarG.b());
        } else {
            oVarD.c(mr.r.ANALYTICS_STORAGE, n.FAILSAFE);
        }
        String strO02 = v5Var.o0();
        b().h();
        O0();
        y yVarT0 = T0(strO02, R0(strO02), g(strO02), oVarD);
        y6Var.e0(((Boolean) kq.q.l(yVarT0.j())).booleanValue());
        if (!TextUtils.isEmpty(yVarT0.k())) {
            y6Var.g0(yVarT0.k());
        }
        b().h();
        O0();
        Iterator it = y6Var.j1().iterator();
        while (true) {
            if (it.hasNext()) {
                q7Var = (com.google.android.gms.internal.measurement.q7) it.next();
                if ("_npa".equals(q7Var.G())) {
                    break;
                }
            } else {
                q7Var = null;
                break;
            }
        }
        if (q7Var != null) {
            mr.r rVar = mr.r.AD_PERSONALIZATION;
            if (oVarD.a(rVar) == n.UNSET) {
                wd wdVarB0 = F0().B0(v5Var.o0(), "_npa");
                if (wdVarB0 != null) {
                    String str = wdVarB0.f16855b;
                    if ("tcf".equals(str)) {
                        oVarD.c(rVar, n.TCF);
                    } else if ("app".equals(str)) {
                        oVarD.c(rVar, n.API);
                    } else {
                        oVarD.c(rVar, n.MANIFEST);
                    }
                } else {
                    Boolean boolR = v5Var.R();
                    if (boolR == null || ((boolR.booleanValue() && q7Var.K() != 1) || !(boolR.booleanValue() || q7Var.K() == 0))) {
                        oVarD.c(rVar, n.API);
                    } else {
                        oVarD.c(rVar, n.MANIFEST);
                    }
                }
            }
        } else {
            int I = I(v5Var.o0(), oVarD);
            com.google.android.gms.internal.measurement.p7 p7VarP = com.google.android.gms.internal.measurement.q7.P();
            p7VarP.w("_npa");
            p7VarP.v(e().a());
            p7VarP.z(I);
            y6Var.n1((com.google.android.gms.internal.measurement.q7) p7VarP.s());
            a().w().c("Setting user property", "non_personalized_ads(_npa)", Integer.valueOf(I));
        }
        y6Var.Z(oVarD.toString());
        boolean zS = this.f16511a.S(v5Var.o0());
        List listA1 = y6Var.a1();
        int i11 = 0;
        for (int i12 = 0; i12 < listA1.size(); i12++) {
            if ("_tcf".equals(((com.google.android.gms.internal.measurement.n6) listA1.get(i12)).H())) {
                com.google.android.gms.internal.measurement.m6 m6Var = (com.google.android.gms.internal.measurement.m6) ((com.google.android.gms.internal.measurement.n6) listA1.get(i12)).q();
                List listV = m6Var.v();
                int i13 = 0;
                while (true) {
                    if (i13 >= listV.size()) {
                        break;
                    }
                    if ("_tcfd".equals(((com.google.android.gms.internal.measurement.r6) listV.get(i13)).F())) {
                        String strH = ((com.google.android.gms.internal.measurement.r6) listV.get(i13)).H();
                        if (zS && strH.length() > 4) {
                            char[] charArray = strH.toCharArray();
                            int i14 = 1;
                            while (true) {
                                if (i14 >= 64) {
                                    break;
                                }
                                if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i14)) {
                                    i11 = i14;
                                    break;
                                }
                                i14++;
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i11 | 1);
                            strH = String.valueOf(charArray);
                        }
                        com.google.android.gms.internal.measurement.q6 q6VarQ = com.google.android.gms.internal.measurement.r6.Q();
                        q6VarQ.w("_tcfd");
                        q6VarQ.y(strH);
                        m6Var.z(i13, q6VarQ);
                    } else {
                        i13++;
                    }
                }
                y6Var.e1(i12, m6Var);
                return;
            }
        }
    }

    final void n0(ae aeVar, long j11) {
        v5 v5VarJ0 = F0().J0((String) kq.q.l(aeVar.f15893a));
        if (v5VarJ0 != null && N0().p(aeVar.f15894b, v5VarJ0.r0())) {
            a().r().b("New GMP App Id passed in. Removing cached database data. appId", p5.x(v5VarJ0.o0()));
            u uVarF0 = F0();
            String strO0 = v5VarJ0.o0();
            uVarF0.j();
            uVarF0.h();
            kq.q.f(strO0);
            try {
                SQLiteDatabase sQLiteDatabaseU0 = uVarF0.u0();
                String[] strArr = {strO0};
                int iDelete = sQLiteDatabaseU0.delete("events", "app_id=?", strArr) + sQLiteDatabaseU0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseU0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseU0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseU0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseU0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseU0.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseU0.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseU0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseU0.delete("consent_settings", "app_id=?", strArr) + sQLiteDatabaseU0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseU0.delete("trigger_uris", "app_id=?", strArr);
                me.a();
                w6 w6Var = uVarF0.f16952a;
                if (w6Var.w().H(null, c5.f16001i1)) {
                    iDelete += sQLiteDatabaseU0.delete("no_data_mode_events", "app_id=?", strArr);
                }
                if (iDelete > 0) {
                    w6Var.a().w().c("Deleted application data. app, records", strO0, Integer.valueOf(iDelete));
                }
            } catch (SQLiteException e11) {
                uVarF0.f16952a.a().o().c("Error deleting application data. appId, error", p5.x(strO0), e11);
            }
            v5VarJ0 = null;
        }
        if (v5VarJ0 != null) {
            boolean z11 = (v5VarJ0.F0() == -2147483648L || v5VarJ0.F0() == aeVar.f15902j) ? false : true;
            String strD0 = v5VarJ0.D0();
            if (z11 || ((v5VarJ0.F0() != -2147483648L || strD0 == null || strD0.equals(aeVar.f15895c)) ? false : true)) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", strD0);
                g0 g0Var = new g0("_au", new e0(bundle), "auto", j11);
                if (B0().H(null, c5.f15986d1)) {
                    j(g0Var, aeVar);
                } else {
                    k(g0Var, aeVar);
                }
            }
        }
    }

    final void o(v5 v5Var, com.google.android.gms.internal.measurement.y6 y6Var) {
        b().h();
        O0();
        com.google.android.gms.internal.measurement.r5 r5VarF0 = com.google.android.gms.internal.measurement.v5.f0();
        byte[] bArrK = v5Var.K();
        if (bArrK != null) {
            try {
                r5VarF0 = (com.google.android.gms.internal.measurement.r5) td.W(r5VarF0, bArrK);
            } catch (zzmr unused) {
                a().r().b("Failed to parse locally stored ad campaign info. appId", p5.x(v5Var.o0()));
            }
        }
        for (com.google.android.gms.internal.measurement.n6 n6Var : y6Var.a1()) {
            if (n6Var.H().equals("_cmp")) {
                String str = (String) td.v(n6Var, "gclid", "");
                String str2 = (String) td.v(n6Var, "gbraid", "");
                String str3 = (String) td.v(n6Var, "gad_source", "");
                String[] strArrSplit = ((String) c5.f15998h1.b(null)).split(",");
                K0();
                if (!td.s(n6Var, strArrSplit).isEmpty()) {
                    long jLongValue = ((Long) td.v(n6Var, "click_timestamp", 0L)).longValue();
                    if (jLongValue <= 0) {
                        jLongValue = n6Var.J();
                    }
                    if ("referrer API v2".equals(td.u(n6Var, "_cis"))) {
                        if (jLongValue > r5VarF0.L()) {
                            if (str.isEmpty()) {
                                r5VarF0.F();
                            } else {
                                r5VarF0.E(str);
                            }
                            if (str2.isEmpty()) {
                                r5VarF0.H();
                            } else {
                                r5VarF0.G(str2);
                            }
                            if (str3.isEmpty()) {
                                r5VarF0.K();
                            } else {
                                r5VarF0.J(str3);
                            }
                            r5VarF0.M(jLongValue);
                            r5VarF0.P();
                            r5VarF0.Q(J(n6Var));
                        }
                    } else if (jLongValue > r5VarF0.C()) {
                        if (str.isEmpty()) {
                            r5VarF0.w();
                        } else {
                            r5VarF0.v(str);
                        }
                        if (str2.isEmpty()) {
                            r5VarF0.y();
                        } else {
                            r5VarF0.x(str2);
                        }
                        if (str3.isEmpty()) {
                            r5VarF0.B();
                        } else {
                            r5VarF0.z(str3);
                        }
                        r5VarF0.D(jLongValue);
                        r5VarF0.N();
                        r5VarF0.O(J(n6Var));
                    }
                }
            }
        }
        if (!((com.google.android.gms.internal.measurement.v5) r5VarF0.s()).equals(com.google.android.gms.internal.measurement.v5.g0())) {
            y6Var.n0((com.google.android.gms.internal.measurement.v5) r5VarF0.s());
        }
        v5Var.J(((com.google.android.gms.internal.measurement.v5) r5VarF0.s()).f());
        if (v5Var.A()) {
            F0().K0(v5Var, false, false);
        }
        if (B0().H(null, c5.f15995g1)) {
            F0().z0(v5Var.o0(), "_lgclid");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final com.google.android.gms.measurement.internal.v5 o0(com.google.android.gms.measurement.internal.ae r13) {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.pd.o0(com.google.android.gms.measurement.internal.ae):com.google.android.gms.measurement.internal.v5");
    }

    final String p(d8 d8Var) {
        if (!d8Var.o(mr.r.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        N0().q0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final String p0(ae aeVar) {
        try {
            return (String) b().r(new hd(this, aeVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e11) {
            a().o().c("Failed to get app instance id. appId", p5.x(aeVar.f15893a), e11);
            return null;
        }
    }

    final void q(List list) {
        kq.q.a(!list.isEmpty());
        if (this.f16535y != null) {
            a().o().a("Set uploading progress before finishing the previous upload");
        } else {
            this.f16535y = new ArrayList(list);
        }
    }

    final List q0(ae aeVar, Bundle bundle) {
        b().h();
        pf.a();
        m mVarB0 = B0();
        String str = aeVar.f15893a;
        if (!mVarB0.H(str, c5.Q0) || str == null) {
            return new ArrayList();
        }
        if (bundle != null) {
            int[] intArray = bundle.getIntArray("uriSources");
            long[] longArray = bundle.getLongArray("uriTimestamps");
            if (intArray != null) {
                if (longArray == null || longArray.length != intArray.length) {
                    a().o().a("Uri sources and timestamps do not match");
                } else {
                    for (int i11 = 0; i11 < intArray.length; i11++) {
                        u uVarF0 = F0();
                        int i12 = intArray[i11];
                        long j11 = longArray[i11];
                        kq.q.f(str);
                        uVarF0.h();
                        uVarF0.j();
                        try {
                            int iDelete = uVarF0.u0().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i12), String.valueOf(j11)});
                            n5 n5VarW = uVarF0.f16952a.a().w();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(iDelete).length() + 46);
                            sb2.append("Pruned ");
                            sb2.append(iDelete);
                            sb2.append(" trigger URIs. appId, source, timestamp");
                            n5VarW.d(sb2.toString(), str, Integer.valueOf(i12), Long.valueOf(j11));
                        } catch (SQLiteException e11) {
                            uVarF0.f16952a.a().o().c("Error pruning trigger URIs. appId", p5.x(str), e11);
                        }
                    }
                }
            }
        }
        u uVarF02 = F0();
        String str2 = aeVar.f15893a;
        kq.q.f(str2);
        uVarF02.h();
        uVarF02.j();
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = uVarF02.u0().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str2}, null, null, "rowid", null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        arrayList.add(new rc(string, cursorQuery.getLong(1), cursorQuery.getInt(2)));
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e12) {
                uVarF02.f16952a.a().o().c("Error querying trigger uris. appId", p5.x(str2), e12);
                arrayList = Collections.EMPTY_LIST;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return arrayList;
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.google.android.gms.measurement.internal.pd] */
    /* JADX WARN: Type inference failed for: r1v12, types: [long] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v22, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v25, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.Cursor] */
    final void r() {
        u uVarF0;
        long jN;
        SQLiteException e11;
        v5 v5VarJ0;
        b().h();
        O0();
        this.f16532v = true;
        try {
            w6 w6Var = this.f16522l;
            w6Var.c();
            Boolean boolX = w6Var.J().x();
            if (boolX == null) {
                a().r().a("Upload data called on the client side before use of service was decided");
            } else if (boolX.booleanValue()) {
                a().o().a("Upload called in the client side when service should be used");
            } else if (this.f16525o > 0) {
                R();
            } else {
                b().h();
                if (this.f16535y != null) {
                    a().w().a("Uploading requested multiple times");
                } else if (E0().m()) {
                    ?? A = e().a();
                    ?? r72 = 0;
                    cursorRawQuery = null;
                    Cursor cursorRawQuery = null;
                    string = null;
                    string = null;
                    String string = null;
                    int iE = B0().E(null, c5.f16003j0);
                    B0();
                    long jN2 = A - m.n();
                    for (int i11 = 0; i11 < iE && M(null, jN2); i11++) {
                    }
                    pf.a();
                    b().h();
                    v0();
                    long jA = this.f16519i.f16888h.a();
                    if (jA != 0) {
                        a().v().b("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(A - jA)));
                    }
                    String strR = F0().r();
                    long j11 = -1;
                    if (TextUtils.isEmpty(strR)) {
                        try {
                            this.A = -1L;
                            uVarF0 = F0();
                            B0();
                            jN = A - m.n();
                            uVarF0.h();
                            uVarF0.j();
                        } catch (Throwable th2) {
                            th = th2;
                            r72 = A;
                        }
                        try {
                            A = uVarF0.u0().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jN)});
                            try {
                                if (A.moveToFirst()) {
                                    string = A.getString(0);
                                } else {
                                    uVarF0.f16952a.a().w().a("No expired configs for apps with pending events");
                                }
                            } catch (SQLiteException e12) {
                                e11 = e12;
                                A = A;
                                uVarF0.f16952a.a().o().b("Error selecting expired configs", e11);
                                if (A != 0) {
                                }
                                if (!TextUtils.isEmpty(string)) {
                                    B(v5VarJ0);
                                }
                                this.f16532v = false;
                                S();
                            }
                        } catch (SQLiteException e13) {
                            e11 = e13;
                            A = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            if (r72 == 0) {
                                throw th;
                            }
                            throw th;
                        }
                        A.close();
                        if (!TextUtils.isEmpty(string) && (v5VarJ0 = F0().J0(string)) != null) {
                            B(v5VarJ0);
                        }
                    } else {
                        if (this.A == -1) {
                            u uVarF02 = F0();
                            try {
                                try {
                                    cursorRawQuery = uVarF02.u0().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                    if (cursorRawQuery.moveToFirst()) {
                                        j11 = cursorRawQuery.getLong(0);
                                    }
                                } catch (SQLiteException e14) {
                                    uVarF02.f16952a.a().o().b("Error querying raw events", e14);
                                    if (cursorRawQuery != null) {
                                    }
                                    this.A = j11;
                                    s(strR, A);
                                    this.f16532v = false;
                                    S();
                                }
                                cursorRawQuery.close();
                                this.A = j11;
                            } finally {
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                            }
                        }
                        s(strR, A);
                    }
                } else {
                    a().w().a("Network not connected, ignoring upload request");
                    R();
                }
            }
            this.f16532v = false;
            S();
        } catch (Throwable th4) {
            this.f16532v = false;
            S();
            throw th4;
        }
    }

    final void r0(String str, g gVar) {
        b().h();
        O0();
        u uVarF0 = F0();
        long j11 = gVar.f16195a;
        sd sdVarN = uVarF0.n(j11);
        if (sdVarN == null) {
            a().r().c("[sgtm] Queued batch doesn't exist. appId, rowId", str, Long.valueOf(j11));
            return;
        }
        String strE = sdVarN.e();
        if (gVar.f16196b != mr.a0.SUCCESS.zza()) {
            if (gVar.f16196b == mr.a0.BACKOFF.zza()) {
                Map map = this.E;
                nd ndVar = (nd) map.get(strE);
                if (ndVar == null) {
                    ndVar = new nd(this);
                    map.put(strE, ndVar);
                } else {
                    ndVar.a();
                }
                a().w().d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str, strE, Long.valueOf((ndVar.c() - e().a()) / 1000));
            }
            u uVarF02 = F0();
            Long lValueOf = Long.valueOf(gVar.f16195a);
            uVarF02.w(lValueOf);
            a().w().c("[sgtm] increased batch retry count after failed client upload. appId, rowId", str, lValueOf);
            return;
        }
        Map map2 = this.E;
        if (map2.containsKey(strE)) {
            map2.remove(strE);
        }
        u uVarF03 = F0();
        Long lValueOf2 = Long.valueOf(j11);
        uVarF03.q(lValueOf2);
        a().w().c("[sgtm] queued batch deleted after successful client upload. appId, rowId", str, lValueOf2);
        long j12 = gVar.f16197c;
        if (j12 > 0) {
            u uVarF04 = F0();
            uVarF04.h();
            uVarF04.j();
            Long lValueOf3 = Long.valueOf(j12);
            kq.q.l(lValueOf3);
            ContentValues contentValues = new ContentValues();
            contentValues.put("upload_type", Integer.valueOf(mr.b0.GOOGLE_SIGNAL.zza()));
            w6 w6Var = uVarF04.f16952a;
            contentValues.put("creation_timestamp", Long.valueOf(w6Var.e().a()));
            try {
                if (uVarF04.u0().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j12), str, String.valueOf(mr.b0.GOOGLE_SIGNAL_PENDING.zza())}) != 1) {
                    w6Var.a().r().c("Google Signal pending batch not updated. appId, rowId", str, lValueOf3);
                }
                a().w().c("[sgtm] queued Google Signal batch updated. appId, signalRowId", str, Long.valueOf(gVar.f16197c));
                u(str);
            } catch (SQLiteException e11) {
                uVarF04.f16952a.a().o().d("Failed to update google Signal pending batch. appid, rowId", str, Long.valueOf(j12), e11);
                throw e11;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00be, code lost:
    
        r22 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x045e A[PHI: r10 r16 r23
      0x045e: PHI (r10v39 java.util.List) = (r10v53 java.util.List), (r10v38 java.util.List) binds: [B:184:0x0484, B:176:0x045c] A[DONT_GENERATE, DONT_INLINE]
      0x045e: PHI (r16v7 java.util.List) = (r16v12 java.util.List), (r16v13 java.util.List) binds: [B:184:0x0484, B:176:0x045c] A[DONT_GENERATE, DONT_INLINE]
      0x045e: PHI (r23v12 android.database.Cursor) = (r23v18 android.database.Cursor), (r23v22 android.database.Cursor) binds: [B:184:0x0484, B:176:0x045c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b A[PHI: r0 r10 r23
      0x006b: PHI (r0v117 java.util.List) = (r0v8 java.util.List), (r0v141 java.util.List) binds: [B:108:0x022a, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r10v57 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v59 android.database.Cursor) binds: [B:108:0x022a, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r23v28 long) = (r23v2 long), (r23v29 long) binds: [B:108:0x022a, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:475:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:476:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void s(java.lang.String r33, long r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.pd.s(java.lang.String, long):void");
    }

    final void s0(boolean z11) {
        R();
    }

    final boolean t(String str, String str2) {
        v5 v5VarJ0 = F0().J0(str);
        if (v5VarJ0 != null && N0().P(str, v5VarJ0.l0())) {
            this.E.remove(str2);
            return true;
        }
        nd ndVar = (nd) this.E.get(str2);
        if (ndVar == null) {
            return true;
        }
        return ndVar.b();
    }

    public final void t0(String str, da daVar) {
        b().h();
        String str2 = this.G;
        if (str2 == null || str2.equals(str) || daVar != null) {
            this.G = str;
            this.F = daVar;
        }
    }

    final void u(String str) {
        com.google.android.gms.internal.measurement.x6 x6VarD;
        b().h();
        O0();
        this.f16532v = true;
        try {
            w6 w6Var = this.f16522l;
            w6Var.c();
            Boolean boolX = w6Var.J().x();
            if (boolX == null) {
                a().r().a("Upload data called on the client side before use of service was decided");
            } else if (boolX.booleanValue()) {
                a().o().a("Upload called in the client side when service should be used");
            } else if (this.f16525o > 0) {
                R();
            } else if (!E0().m()) {
                a().w().a("Network not connected, ignoring upload request");
                R();
            } else if (F0().p(str)) {
                u uVarF0 = F0();
                kq.q.f(str);
                uVarF0.h();
                uVarF0.j();
                List listO = uVarF0.o(str, mr.e0.f(mr.b0.GOOGLE_SIGNAL), 1);
                sd sdVar = listO.isEmpty() ? null : (sd) listO.get(0);
                if (sdVar != null && (x6VarD = sdVar.d()) != null) {
                    a().w().d("[sgtm] Uploading data from upload queue. appId, type, url", str, sdVar.f(), sdVar.e());
                    byte[] bArrF = x6VarD.f();
                    if (Log.isLoggable(a().z(), 2)) {
                        a().w().d("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(bArrF.length), K0().K(x6VarD));
                    }
                    bd bdVarA = sdVar.a();
                    this.f16531u = true;
                    E0().n(str, bdVarA, x6VarD, new fd(this, str, sdVar));
                }
            } else {
                a().w().b("[sgtm] Upload queue has no batches for appId", str);
            }
            this.f16532v = false;
            S();
        } catch (Throwable th2) {
            this.f16532v = false;
            S();
            throw th2;
        }
    }

    final /* synthetic */ void u0(qd qdVar) {
        b().h();
        this.f16521k = new g6(this);
        u uVar = new u(this);
        uVar.k();
        this.f16513c = uVar;
        B0().t((l) kq.q.l(this.f16511a));
        xb xbVar = new xb(this);
        xbVar.k();
        this.f16519i = xbVar;
        e eVar = new e(this);
        eVar.k();
        this.f16516f = eVar;
        ba baVar = new ba(this);
        baVar.k();
        this.f16518h = baVar;
        uc ucVar = new uc(this);
        ucVar.k();
        this.f16515e = ucVar;
        this.f16514d = new x5(this);
        if (this.f16528r != this.f16529s) {
            a().o().c("Not all upload components initialized", Integer.valueOf(this.f16528r), Integer.valueOf(this.f16529s));
        }
        this.f16523m.set(true);
        a().w().a("UploadController is now fully initialized");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x000d, B:19:0x005a, B:22:0x0080, B:13:0x001e, B:15:0x0048, B:17:0x0052, B:18:0x0056), top: B:27:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void v(@androidx.annotation.NonNull java.lang.String r4, int r5, java.lang.Throwable r6, byte[] r7, com.google.android.gms.measurement.internal.sd r8) {
        /*
            r3 = this;
            com.google.android.gms.measurement.internal.s6 r0 = r3.b()
            r0.h()
            r3.O0()
            r0 = 0
            if (r7 != 0) goto L13
            byte[] r7 = new byte[r0]     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r4 = move-exception
            goto L9b
        L13:
            r1 = 200(0xc8, float:2.8E-43)
            if (r5 == r1) goto L1c
            r1 = 204(0xcc, float:2.86E-43)
            if (r5 != r1) goto L5a
            r5 = r1
        L1c:
            if (r6 != 0) goto L5a
            com.google.android.gms.measurement.internal.u r6 = r3.F0()     // Catch: java.lang.Throwable -> L10
            long r7 = r8.c()     // Catch: java.lang.Throwable -> L10
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L10
            r6.q(r7)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.p5 r6 = r3.a()     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.n5 r6 = r6.w()     // Catch: java.lang.Throwable -> L10
            java.lang.String r7 = "Successfully uploaded batch from upload queue. appId, status"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            r6.c(r7, r4, r5)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.u5 r5 = r3.E0()     // Catch: java.lang.Throwable -> L10
            boolean r5 = r5.m()     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto L56
            com.google.android.gms.measurement.internal.u r5 = r3.F0()     // Catch: java.lang.Throwable -> L10
            boolean r5 = r5.p(r4)     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto L56
            r3.u(r4)     // Catch: java.lang.Throwable -> L10
            goto L95
        L56:
            r3.R()     // Catch: java.lang.Throwable -> L10
            goto L95
        L5a:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L10
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L10
            r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> L10
            int r7 = r1.length()     // Catch: java.lang.Throwable -> L10
            r2 = 32
            int r7 = java.lang.Math.min(r2, r7)     // Catch: java.lang.Throwable -> L10
            java.lang.String r7 = r1.substring(r0, r7)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.p5 r1 = r3.a()     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.n5 r1 = r1.t()     // Catch: java.lang.Throwable -> L10
            java.lang.String r2 = "Network upload failed. Will retry later. appId, status, error"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            if (r6 != 0) goto L80
            r6 = r7
        L80:
            r1.d(r2, r4, r5, r6)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.u r4 = r3.F0()     // Catch: java.lang.Throwable -> L10
            long r5 = r8.c()     // Catch: java.lang.Throwable -> L10
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            r4.w(r5)     // Catch: java.lang.Throwable -> L10
            r3.R()     // Catch: java.lang.Throwable -> L10
        L95:
            r3.f16531u = r0
            r3.S()
            return
        L9b:
            r3.f16531u = r0
            r3.S()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.pd.v(java.lang.String, int, java.lang.Throwable, byte[], com.google.android.gms.measurement.internal.sd):void");
    }

    final void w(String str, boolean z11, Long l11, Long l12) {
        v5 v5VarJ0 = F0().J0(str);
        if (v5VarJ0 != null) {
            v5VarJ0.e0(z11);
            v5VarJ0.g0(l11);
            v5VarJ0.i0(l12);
            if (v5VarJ0.A()) {
                F0().K0(v5VarJ0, false, false);
            }
        }
    }

    final void x(String str, com.google.android.gms.internal.measurement.y6 y6Var) {
        int iX;
        int iIndexOf;
        Set setF = D0().F(str);
        if (setF != null) {
            y6Var.U0(setF);
        }
        if (D0().J(str)) {
            y6Var.C();
        }
        if (D0().K(str)) {
            String strY = y6Var.y();
            if (!TextUtils.isEmpty(strY) && (iIndexOf = strY.indexOf(".")) != -1) {
                y6Var.z(strY.substring(0, iIndexOf));
            }
        }
        if (D0().L(str) && (iX = td.X(y6Var, "_id")) != -1) {
            y6Var.q1(iX);
        }
        if (D0().M(str)) {
            y6Var.K0();
        }
        if (D0().N(str)) {
            y6Var.U();
            if (g(str).o(mr.r.ANALYTICS_STORAGE)) {
                Map map = this.D;
                md mdVar = (md) map.get(str);
                if (mdVar == null || mdVar.f16419b + B0().D(str, c5.f16009l0) < e().c()) {
                    mdVar = new md(this, (byte[]) null);
                    map.put(str, mdVar);
                }
                y6Var.V0(mdVar.f16418a);
            }
        }
        if (D0().O(str)) {
            y6Var.T0();
        }
    }

    final /* synthetic */ w6 x0() {
        return this.f16522l;
    }

    final void y(com.google.android.gms.internal.measurement.y6 y6Var, ld ldVar) {
        for (int i11 = 0; i11 < y6Var.b1(); i11++) {
            com.google.android.gms.internal.measurement.m6 m6Var = (com.google.android.gms.internal.measurement.m6) y6Var.c1(i11).q();
            Iterator it = m6Var.v().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if ("_c".equals(((com.google.android.gms.internal.measurement.r6) it.next()).F())) {
                    if (ldVar.f16378a.Z0() >= B0().E(ldVar.f16378a.E(), c5.f16012m0)) {
                        int iE = B0().E(ldVar.f16378a.E(), c5.f16038z0);
                        String strL0 = null;
                        if (iE <= 0) {
                            if (B0().H(ldVar.f16378a.E(), c5.S0)) {
                                strL0 = N0().l0();
                                com.google.android.gms.internal.measurement.q6 q6VarQ = com.google.android.gms.internal.measurement.r6.Q();
                                q6VarQ.w("_tu");
                                q6VarQ.y(strL0);
                                m6Var.B((com.google.android.gms.internal.measurement.r6) q6VarQ.s());
                            }
                            com.google.android.gms.internal.measurement.q6 q6VarQ2 = com.google.android.gms.internal.measurement.r6.Q();
                            q6VarQ2.w("_tr");
                            q6VarQ2.B(1L);
                            m6Var.B((com.google.android.gms.internal.measurement.r6) q6VarQ2.s());
                            rc rcVarI = K0().I(ldVar.f16378a.E(), y6Var, m6Var, strL0);
                            if (rcVarI != null) {
                                a().w().c("Generated trigger URI. appId, uri", ldVar.f16378a.E(), rcVarI.f16604a);
                                F0().K(ldVar.f16378a.E(), rcVarI);
                                Deque deque = this.f16527q;
                                if (!deque.contains(ldVar.f16378a.E())) {
                                    deque.add(ldVar.f16378a.E());
                                }
                            }
                        } else if (F0().L0(h(), ldVar.f16378a.E(), false, false, false, false, false, false, true).f16543g > iE) {
                            com.google.android.gms.internal.measurement.q6 q6VarQ3 = com.google.android.gms.internal.measurement.r6.Q();
                            q6VarQ3.w("_tnr");
                            q6VarQ3.B(1L);
                            m6Var.B((com.google.android.gms.internal.measurement.r6) q6VarQ3.s());
                        } else {
                            if (B0().H(ldVar.f16378a.E(), c5.S0)) {
                                strL0 = N0().l0();
                                com.google.android.gms.internal.measurement.q6 q6VarQ4 = com.google.android.gms.internal.measurement.r6.Q();
                                q6VarQ4.w("_tu");
                                q6VarQ4.y(strL0);
                                m6Var.B((com.google.android.gms.internal.measurement.r6) q6VarQ4.s());
                            }
                            com.google.android.gms.internal.measurement.q6 q6VarQ5 = com.google.android.gms.internal.measurement.r6.Q();
                            q6VarQ5.w("_tr");
                            q6VarQ5.B(1L);
                            m6Var.B((com.google.android.gms.internal.measurement.r6) q6VarQ5.s());
                            rc rcVarI2 = K0().I(ldVar.f16378a.E(), y6Var, m6Var, strL0);
                            if (rcVarI2 != null) {
                                a().w().c("Generated trigger URI. appId, uri", ldVar.f16378a.E(), rcVarI2.f16604a);
                                F0().K(ldVar.f16378a.E(), rcVarI2);
                                Deque deque2 = this.f16527q;
                                if (!deque2.contains(ldVar.f16378a.E())) {
                                    deque2.add(ldVar.f16378a.E());
                                }
                            }
                        }
                    }
                    y6Var.d1(i11, (com.google.android.gms.internal.measurement.n6) m6Var.s());
                }
            }
        }
    }

    final /* synthetic */ Deque y0() {
        return this.f16527q;
    }

    final void z(String str, com.google.android.gms.internal.measurement.q6 q6Var, Bundle bundle, String str2) {
        List listB = com.google.android.gms.common.util.f.b("_o", "_sn", "_sc", "_si");
        long jY = (yd.N(q6Var.v()) || yd.N(str)) ? B0().y(str2, true) : B0().x(str2, true);
        long jCodePointCount = q6Var.x().codePointCount(0, q6Var.x().length());
        yd ydVarN0 = N0();
        String strV = q6Var.v();
        B0();
        String strQ = ydVarN0.q(strV, 40, true);
        if (jCodePointCount <= jY || listB.contains(q6Var.v())) {
            return;
        }
        if ("_ev".equals(q6Var.v())) {
            bundle.putString("_ev", N0().q(q6Var.x(), B0().y(str2, true), true));
            return;
        }
        a().t().c("Param value is too long; discarded. Name, value length", strQ, Long.valueOf(jCodePointCount));
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", 4L);
            if (bundle.getString("_ev") == null) {
                bundle.putString("_ev", strQ);
                bundle.putLong("_el", jCodePointCount);
            }
        }
        bundle.remove(q6Var.v());
    }

    final /* synthetic */ void z0(long j11) {
        this.I = j11;
    }
}
