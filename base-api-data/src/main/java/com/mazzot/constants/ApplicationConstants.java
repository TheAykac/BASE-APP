package com.mazzot.constants;

public final class ApplicationConstants {

    public static final String DEFAULT_DIALECT = "TR";
    public static final String TR_DIALECT = "TR";
    public static final String EN_DIALECT = "EN";
    public static final Integer REVIEW_PERSON_ID = 90000000;
    public static final String APP_USER = "APP_USER";
    public static final String COMPANY_CODE = "GAR";
    public static final int REST_TIMEOUT = 10_000;
    public static final int REST_MAX_MEMORY_SIZE = 16 * 1024 * 1024;
    public static final String SECURE_RANDOM_ALGORITHM = "SHA1PRNG";
    public static final String SHA_256 = "SHA-256";
    public static final String ACCESS_TOKEN_HEADER = "access_token";

    private ApplicationConstants() {
        throw new IllegalStateException("Constants Class");
    }

    public enum SpringProfiles {
        LCL("local"), DVL("dvl"), TST("tst"), QAS("qas"), PRD("prd");

        private final String profile;

        SpringProfiles(String profile) {

            this.profile = profile;
        }

        @Override
        public String toString() {
            return this.profile;
        }
    }
}