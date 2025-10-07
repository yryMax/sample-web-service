<template>
  <div>
    <el-form :model="prison" @submit.prevent="submitPrisonInfo" label-width="120px">
      <el-form-item label="Prison Name">
        <el-input v-model="prison.name" placeholder="Enter the prison name" />
      </el-form-item>

      <el-form-item label="Coordinates">
        <el-input v-model="prison.coordinates" placeholder="lat,lng format" />
      </el-form-item>

      <el-form-item label="Gender Restriction">
        <el-select v-model="prison.genderRestriction" placeholder="Select gender restriction">
          <el-option label="Male" value="Male"></el-option>
          <el-option label="Female" value="Female"></el-option>
          <el-option label="No Restriction" value="No Restriction"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Security Level">
        <el-select v-model="prison.securityLevel" placeholder="Select security level">
          <el-option label="Low" value="Low"></el-option>
          <el-option label="Medium" value="Medium"></el-option>
          <el-option label="High" value="High"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Description">
        <el-input
          type="textarea"
          v-model="prison.description"
          placeholder="Enter a brief description"
          rows="6" 
        />
       </el-form-item> 

      <el-form-item>
        <el-button type="primary" @click="submitPrisonInfo">Submit</el-button>
        <el-button type="info" @click="autoExtract">Auto Extraction</el-button> 
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
import { ElNotification } from 'element-plus';
import { uploadPrisonInfo, uploadPrisonDescription } from '@/api';
export default {
  name: 'PrisonForm',
  data() {
    return {
      prison: {
        name: '',
        coordinates: '',
        genderRestriction: '',
        securityLevel: '',
        description: ''
      }
    };
  },
  methods: {
    submitPrisonInfo() {
      ElNotification({
        title: 'Uploading',
        message: 'Uploading prison information...',
        type: 'info',
        duration: 1000
      });

      uploadPrisonInfo(this.prison)
        .then(response => console.log(response))
        .then(data => {
          console.log(data);
          ElNotification({
            title: 'Success',
            message: 'Prison information uploaded successfully',
            type: 'success'
          });
        })
        .catch(error => {
          console.log(error);
          ElNotification({
            title: 'Error',
            message: 'Failed to upload prison information',
            type: 'error'
          });
        });
    },
    autoExtract() {
      ElNotification({
        title: 'Uploading',
        message: 'Uploading prison information...',
        type: 'info',
        duration: 1000
      });
      uploadPrisonDescription({
        description: this.prison.description
      })
      .then(response => {
        console.log(response);
        return response.json()
      })
        .then(data => {

          this.prison.name = data.name || '';
          this.prison.genderRestriction = data.genderRestriction || '';
          this.prison.securityLevel = data.securityLevel || '';
          console.log(data);
          ElNotification({
            title: 'Success',
            message: 'Prison description uploaded successfully',
            type: 'success'
          });
        })
        .catch(error => {
          console.log(error);
          ElNotification({
            title: 'Error',
            message: 'Failed to analyse prison information',
            type: 'error'
          });
        });
    }
  }
};
</script>

<style>
.el-form {
  width: 50%;
  margin: 0 auto;
}
</style>
