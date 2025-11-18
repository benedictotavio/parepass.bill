package br.com.parepass.bill.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

@Getter @Setter
@NoArgsConstructor
@DynamoDbBean
public class User {

    private String email;
    private String name;
    private Boolean enabled;
    private Long createdAt;

    @DynamoDbPartitionKey
    public String getEmail() {
        return email;
    }
}

