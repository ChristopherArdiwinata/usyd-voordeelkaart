package com.modiface.mfemakeupkit.effects;

/* JADX INFO: loaded from: classes4.dex */
public class MFEMakeupShadeInfo {
    public float lipPlumping = 0.0f;
    public final MFEMakeupLayer makeupLayer;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20928a;

        static {
            int[] iArr = new int[MFEMakeupProductCategory.values().length];
            f20928a = iArr;
            try {
                iArr[MFEMakeupProductCategory.Lip.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20928a[MFEMakeupProductCategory.LipLiner.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20928a[MFEMakeupProductCategory.Highlight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20928a[MFEMakeupProductCategory.Contour.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20928a[MFEMakeupProductCategory.Blush.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20928a[MFEMakeupProductCategory.Concealer.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20928a[MFEMakeupProductCategory.EyeLiner.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20928a[MFEMakeupProductCategory.Mascara.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20928a[MFEMakeupProductCategory.FalseLash.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20928a[MFEMakeupProductCategory.EyeShadow.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20928a[MFEMakeupProductCategory.Foundation.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20928a[MFEMakeupProductCategory.Cushion.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20928a[MFEMakeupProductCategory.SettingSpray.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f20928a[MFEMakeupProductCategory.Brow.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f20928a[MFEMakeupProductCategory.Undefined.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public MFEMakeupShadeInfo(MFEMakeupLayer mFEMakeupLayer) {
        this.makeupLayer = mFEMakeupLayer;
    }

    public boolean applyToLook(MFEMakeupLook mFEMakeupLook, MFEMakeupProductCategory mFEMakeupProductCategory, boolean z11) {
        if (this.makeupLayer == null) {
            return false;
        }
        switch (a.f20928a[mFEMakeupProductCategory.ordinal()]) {
            case 1:
                if (z11) {
                    mFEMakeupLook.lipLayers.clear();
                }
                mFEMakeupLook.lipLayers.add(this.makeupLayer);
                mFEMakeupLook.lipVolume = this.lipPlumping;
                break;
            case 2:
                mFEMakeupLook.lipLinerLayer = this.makeupLayer;
                break;
            case 3:
            case 4:
            case 5:
                if (z11) {
                    mFEMakeupLook.blushLayers.clear();
                }
                MFEMakeupLayer mFEMakeupLayer = this.makeupLayer;
                if (mFEMakeupLayer instanceof MFEMakeupDeformableCustomLayer) {
                    mFEMakeupLook.blushLayers.add((MFEMakeupDeformableCustomLayer) mFEMakeupLayer);
                } else if (mFEMakeupLayer instanceof MFEMakeupBlushLayer) {
                    mFEMakeupLook.blushLayers.add((MFEMakeupBlushLayer) mFEMakeupLayer);
                }
                break;
            case 6:
                MFEMakeupLayer mFEMakeupLayer2 = this.makeupLayer;
                if (mFEMakeupLayer2 instanceof MFEMakeupDeformableCustomLayer) {
                    mFEMakeupLook.concealerLayer = (MFEMakeupDeformableCustomLayer) mFEMakeupLayer2;
                } else if (mFEMakeupLayer2 instanceof MFEMakeupConcealerLayer) {
                    mFEMakeupLook.concealerLayer = (MFEMakeupConcealerLayer) mFEMakeupLayer2;
                }
                break;
            case 7:
                if (z11) {
                    mFEMakeupLook.eyeLinerLayers.clear();
                }
                MFEMakeupLayer mFEMakeupLayer3 = this.makeupLayer;
                if (mFEMakeupLayer3 instanceof MFEMakeupDeformableCustomLayer) {
                    mFEMakeupLook.eyeLinerLayers.add((MFEMakeupDeformableCustomLayer) mFEMakeupLayer3);
                } else if (mFEMakeupLayer3 instanceof MFEMakeupEyeLinerLayer) {
                    mFEMakeupLook.eyeLinerLayers.add((MFEMakeupEyeLinerLayer) mFEMakeupLayer3);
                }
                break;
            case 8:
            case 9:
                if (z11) {
                    mFEMakeupLook.mascaraLayers.clear();
                }
                MFEMakeupLayer mFEMakeupLayer4 = this.makeupLayer;
                if (mFEMakeupLayer4 instanceof MFEMakeupDeformableCustomLayer) {
                    mFEMakeupLook.mascaraLayers.add((MFEMakeupDeformableCustomLayer) mFEMakeupLayer4);
                } else if (mFEMakeupLayer4 instanceof MFEMakeupMascaraLayer) {
                    mFEMakeupLook.mascaraLayers.add((MFEMakeupMascaraLayer) mFEMakeupLayer4);
                }
                break;
            case 10:
                if (z11) {
                    mFEMakeupLook.eyeShadowLayers.clear();
                }
                MFEMakeupLayer mFEMakeupLayer5 = this.makeupLayer;
                if (mFEMakeupLayer5 instanceof MFEMakeupDeformableCustomLayer) {
                    mFEMakeupLook.eyeShadowLayers.add((MFEMakeupDeformableCustomLayer) mFEMakeupLayer5);
                } else if (mFEMakeupLayer5 instanceof MFEMakeupEyeshadowLayer) {
                    mFEMakeupLook.eyeShadowLayers.add((MFEMakeupEyeshadowLayer) mFEMakeupLayer5);
                }
                break;
            case 11:
                mFEMakeupLook.foundationLayer = this.makeupLayer;
                break;
            case 12:
                mFEMakeupLook.cushionLayer = this.makeupLayer;
                break;
            case 13:
                mFEMakeupLook.settingSprayLayer = this.makeupLayer;
                break;
            case 14:
                MFEMakeupLayer mFEMakeupLayer6 = this.makeupLayer;
                if (mFEMakeupLayer6 instanceof BrowLayer) {
                    mFEMakeupLook.browLayer = (BrowLayer) mFEMakeupLayer6;
                }
                break;
        }
        return false;
    }
}
