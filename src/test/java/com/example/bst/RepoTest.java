package com.example.bst;

import com.example.bst.model.TreeRecord;
import com.example.bst.repo.TreeRecordRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class RepoTest {

    @Autowired TreeRecordRepository repo;

    @Test
    void savesAndReads() {
        var saved = repo.save(new TreeRecord("1,2,3", "{\"value\":1}"));
        var fetched = repo.findById(saved.getId()).orElseThrow();
        assertThat(fetched.getInputNumbers()).isEqualTo("1,2,3");
        assertThat(fetched.getTreeJson()).isEqualTo("{\"value\":1}");
    }
}
