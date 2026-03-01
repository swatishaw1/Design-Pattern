public class User {
    private final String userId;
    private final String name;
    private final String emailId;

    public User(UserBuilder userBuilder) {
        this.userId = userBuilder.userId;
        this.emailId = userBuilder.emailId;
        this.name = userBuilder.name;
    }

    public static UserBuilder builder() {
        return new UserBuilder();
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmailId() {
        return emailId;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("User{");
        sb.append("userId=").append(userId);
        sb.append(", name=").append(name);
        sb.append(", emailId=").append(emailId);
        sb.append('}');
        return sb.toString();
    }

    static class UserBuilder {
        private String userId;
        private String name;
        private String emailId;

        public UserBuilder() {

        }

        public UserBuilder setUserId(String userId) {
            this.userId = userId;
            return this;
        }

        public UserBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public UserBuilder setEmailId(String emailId) {
            this.emailId = emailId;
            return this;
        }

        public User build() {
            return new User(this);
        }

    }
}
